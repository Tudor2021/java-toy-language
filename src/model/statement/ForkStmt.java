package model.statement;
import model.myException.MyException;
import model.state.MyDictionary;
import model.state.ProgramState;
import model.state.StackExecutionStack;
import model.type.Type;
public class ForkStmt implements Statement {
    private final Statement statement;
    public ForkStmt(Statement statement) {
        this.statement = statement;
    }
    @Override
    public ProgramState execute(ProgramState state) throws Exception {
        
        StackExecutionStack newStack = new StackExecutionStack();
        
        var newSymTable = state.symbolTable().clone();
        
        newStack.push(statement);
        return new ProgramState(
                newStack,
                newSymTable,
                state.out(),
                state.fileTable(),
                state.heap());
    }
    @Override
    public MyDictionary<String, Type> typecheck(MyDictionary<String, Type> typeEnv) throws MyException {
        
        statement.typecheck(typeEnv.clone());
        return typeEnv;
    }
    @Override
    public String toString() {
        return "fork(" + statement.toString() + ")";
    }
}
