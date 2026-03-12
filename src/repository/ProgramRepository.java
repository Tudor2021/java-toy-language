package repository;

import model.myException.MyException;
import model.state.ProgramState;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ProgramRepository implements Repository {
    private List<ProgramState> programStates;
    private final String logFilePath;

    public ProgramRepository(String logFilePath) {
        this.logFilePath = logFilePath;
        this.programStates = new ArrayList<>();
    }

    @Override
    public void setPrgList(List<ProgramState> states) {
        programStates = states;
    }

    @Override
    public List<ProgramState> getPrgList() {
        return programStates;
    }

    @Override
    public void logProgramState() throws Exception {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(
                new FileWriter(logFilePath, true)))) {

            for (ProgramState programState : programStates) {
                out.println("Id: " + programState.getId());
                out.println("ExeStack:");
                out.println(programState.executionStack().Format());

                out.println("SymTable:");
                out.println(programState.symbolTable());

                out.println("Heap:");
                out.println(programState.heap());

                out.println("Out:");
                out.println(programState.out());

                out.println("FileTable:");
                out.println(programState.fileTable());

                out.println("------------\n");
            }

        } catch (IOException e) {
            throw new MyException("Could not write log file: " + e.getMessage());
        }
    }

}
