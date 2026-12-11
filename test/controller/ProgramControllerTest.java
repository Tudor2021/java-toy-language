package controller;

import model.expression.ArithmeticExpression;
import model.expression.ConstantExpression;
import model.expression.Expression;
import model.expression.ReadHeapExpression;
import model.expression.RelationalExpression;
import model.expression.VariableExpression;
import model.myException.MyException;
import model.state.ListOut;
import model.state.MapFileTable;
import model.state.MapHeap;
import model.state.MapSymbolTable;
import model.state.MyDictionary;
import model.state.ProgramState;
import model.state.StackExecutionStack;
import model.statement.AssignmentStatement;
import model.statement.CompoundStatement;
import model.statement.ForkStmt;
import model.statement.NewStatement;
import model.statement.PrintStatement;
import model.statement.Statement;
import model.statement.VarDeclStatement;
import model.statement.WhileStatement;
import model.statement.WriteHeapStatement;
import model.type.BoolType;
import model.type.IntType;
import model.type.RefType;
import model.value.IntValue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import repository.ProgramRepository;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Timeout(10)
class ProgramControllerTest {

    @TempDir
    Path logs;

    private static Statement seq(Statement... statements) {
        Statement result = statements[statements.length - 1];
        for (int i = statements.length - 2; i >= 0; i--) {
            result = new CompoundStatement(statements[i], result);
        }
        return result;
    }

    private static Expression num(int value) {
        return new ConstantExpression(new IntValue(value));
    }

    private static Expression var(String name) {
        return new VariableExpression(name);
    }

    private static Expression deref(Expression expression) {
        return new ReadHeapExpression(expression);
    }

    /** Type checks the program, runs it to the end and returns its state. */
    private ProgramState run(Statement program) throws Exception {
        program.typecheck(new MyDictionary<>());
        var stack = new StackExecutionStack();
        stack.push(program);
        var state = new ProgramState(stack, new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap());
        var repository = new ProgramRepository(logs.resolve("log.txt").toString());
        repository.getPrgList().add(state);
        new ProgramController(repository).allSteps();
        return state;
    }

    private static List<String> output(ProgramState state) {
        return state.out().getContent().stream().map(Object::toString).toList();
    }

    @Test
    void runsALoop() throws Exception {
        var state = run(seq(
                new VarDeclStatement(new IntType(), "v"),
                new AssignmentStatement(num(3), "v"),
                new WhileStatement(new RelationalExpression(">", var("v"), num(0)), seq(
                        new PrintStatement(var("v")),
                        new AssignmentStatement(new ArithmeticExpression('-', var("v"), num(1)), "v")))));
        assertEquals(List.of("3", "2", "1"), output(state));
    }

    @Test
    void forkSharesTheHeapButNotTheVariables() throws Exception {
        var state = run(seq(
                new VarDeclStatement(new IntType(), "v"),
                new VarDeclStatement(new RefType(new IntType()), "a"),
                new AssignmentStatement(num(10), "v"),
                new NewStatement("a", num(22)),
                new ForkStmt(seq(
                        new WriteHeapStatement("a", num(30)),
                        new AssignmentStatement(num(32), "v"),
                        new PrintStatement(var("v")))),
                new PrintStatement(var("v")),
                new PrintStatement(var("v")),
                new PrintStatement(var("v")),
                new PrintStatement(deref(var("a")))));
        assertEquals(List.of("10", "10", "10", "30", "32"), output(state).stream().sorted().toList());
    }

    @Test
    void runsMoreProgramsThanPoolThreads() throws Exception {
        var state = run(seq(
                new ForkStmt(new PrintStatement(num(1))),
                new ForkStmt(new PrintStatement(num(2))),
                new ForkStmt(new PrintStatement(num(3))),
                new ForkStmt(new PrintStatement(num(4)))));
        assertEquals(Set.of("1", "2", "3", "4"), Set.copyOf(output(state)));
    }

    @Test
    void keepsACellThatIsOnlyReachableThroughTheHeap() throws Exception {
        var state = run(seq(
                new VarDeclStatement(new RefType(new IntType()), "v"),
                new NewStatement("v", num(20)),
                new VarDeclStatement(new RefType(new RefType(new IntType())), "a"),
                new NewStatement("a", var("v")),
                new NewStatement("v", num(30)),
                new PrintStatement(deref(deref(var("a"))))));
        assertEquals(List.of("20"), output(state));
    }

    @Test
    void freesACellOnceNothingPointsToIt() throws Exception {
        var state = run(seq(
                new VarDeclStatement(new RefType(new IntType()), "v"),
                new NewStatement("v", num(1)),
                new NewStatement("v", num(2)),
                new PrintStatement(deref(var("v")))));
        assertEquals(List.of("2"), output(state));
        assertEquals(Set.of(2), state.heap().getContent().keySet());
    }

    @Test
    void typeCheckerRejectsAMismatchBeforeRunning() {
        var program = seq(
                new VarDeclStatement(new BoolType(), "v"),
                new AssignmentStatement(num(1), "v"));
        var error = assertThrows(MyException.class, () -> program.typecheck(new MyDictionary<>()));
        assertTrue(error.getMessage().contains("different types"));
    }
}
