package model.state;

public class ProgramState {
    private ExecutionStack executionStack;
    private SymbolTable symbolTable;
    private Out out;
    private FileTable fileTable;
    private Heap heap;
    private int id;
    private static int idGenerator = 0;

    public ProgramState(ExecutionStack executionStack, SymbolTable symbolTable, Out out, FileTable fileTable, Heap heap) {
        this.executionStack = executionStack;
        this.symbolTable = symbolTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        synchronized (ProgramState.class) {
            this.id = ++idGenerator;
        }
    }

    public int getId() {
        return id;
    }

    public ExecutionStack executionStack() {
        return executionStack;
    }

    public SymbolTable symbolTable() {
        return symbolTable;
    }

    public Out out() {
        return out;
    }

    public FileTable fileTable() {
        return fileTable;
    }

    public Heap heap() {
        return heap;
    }

    public void setExecutionStack(ExecutionStack executionStack) {
        this.executionStack = executionStack;
    }

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public void setOut(Out out) {
        this.out = out;
    }

    public void setFileTable(FileTable fileTable) {
        this.fileTable = fileTable;
    }

    public void setHeap(Heap heap) {
        this.heap = heap;
    }

    public Boolean isNotCompleted() {
        return !executionStack.isEmpty();
    }

    public ProgramState oneStep() throws Exception {
        if (executionStack.isEmpty()) {
            throw new Exception("Program state stack is empty");
        }
        var command = executionStack.pop();
        return command.execute(this);
    }

    @Override
    public String toString() {
        return "Id: " + id +
                "\nExecution Stack: " + executionStack.Format() +
                "\nSymbol Table: " + symbolTable +
                "\nOutput: " + out +
                "\nFile Table: " + fileTable +
                "\nHeap: " + heap;
    }
}
