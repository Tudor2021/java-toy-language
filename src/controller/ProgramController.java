package controller;

import model.state.ProgramState;
import repository.Repository;
import model.value.Value;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class ProgramController implements Controller {
    private final Repository repository;
    private ExecutorService executor;

    public ProgramController(Repository repository) {
        this.repository = repository;
        this.executor = Executors.newFixedThreadPool(2);
    }

    public Repository getRepository() {
        return repository;
    }

    @Override
    public void allSteps() throws Exception {
        executor = Executors.newFixedThreadPool(2);
        List<ProgramState> programList = removeCompletedPrg(repository.getPrgList());

        while (!programList.isEmpty()) {

            collectGarbage(programList);

            oneStepForAllPrg(programList);

            programList = removeCompletedPrg(repository.getPrgList());
        }

        executor.shutdownNow();

        repository.setPrgList(programList);

    }

    @Override
    public ProgramState oneStep(ProgramState programState) throws Exception {

        return programState.oneStep();
    }

    public void oneStepForAllPrg(List<ProgramState> prgList) throws InterruptedException {

        logPrograms();

        List<Callable<ProgramState>> callList = prgList.stream()
                .map((ProgramState p) -> (Callable<ProgramState>) (p::oneStep))
                .collect(Collectors.toList());

        List<ProgramState> newPrgList = executor.invokeAll(callList).stream()
                .map(future -> {
                    try {
                        return future.get();
                    } catch (Exception e) {

                        Throwable cause = e.getCause();
                        if (cause != null) {
                            System.out.println("Error executing step: " + cause);
                            cause.printStackTrace();
                        } else {
                            System.out.println("Error executing step: " + e.getMessage());
                        }

                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        prgList.addAll(newPrgList);

        logPrograms();

        repository.setPrgList(prgList);
    }

    public void executeOneStep() throws InterruptedException {
        executor = Executors.newFixedThreadPool(2);
        List<ProgramState> programList = removeCompletedPrg(repository.getPrgList());

        if (programList.size() > 0) {
            collectGarbage(programList);

            oneStepForAllPrg(programList);

            programList = removeCompletedPrg(repository.getPrgList());
            repository.setPrgList(programList);
        }
        executor.shutdownNow();
    }

    private List<ProgramState> removeCompletedPrg(List<ProgramState> inPrgList) {
        return inPrgList.stream()
                .filter(ProgramState::isNotCompleted)
                .collect(Collectors.toList());
    }

    private void logPrograms() {
        try {
            repository.logProgramState();
        } catch (Exception e) {
            System.out.println("Error executing log: " + e.getMessage());
        }
    }

    private void collectGarbage(List<ProgramState> programList) {
        List<Value> roots = programList.stream()
                .flatMap(p -> p.symbolTable().getValues().stream())
                .collect(Collectors.toList());
        var heap = programList.get(0).heap();
        heap.setContent(GarbageCollector.collect(roots, heap.getContent()));
    }
}
