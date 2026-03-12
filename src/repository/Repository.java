package repository;

import model.state.ProgramState;

import java.util.List;

public interface Repository {

    void setPrgList(List<ProgramState> programStates);

    List<ProgramState> getPrgList();

    void logProgramState() throws Exception;

}
