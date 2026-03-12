package model.statement;

import model.expression.Expression;
import model.myException.MyException;
import model.state.MyDictionary;
import model.state.ProgramState;
import model.type.Type;

public record PrintStatement(Expression expression) implements Statement {

    @Override

    public ProgramState execute(ProgramState state) throws Exception {
        state.out().add(expression.evaluate(state.symbolTable(), state.heap()));
        return null;
    }

    @Override
    public MyDictionary<String, Type> typecheck(
            MyDictionary<String, Type> typeEnv) throws MyException {

        expression.typecheck(typeEnv);
        return typeEnv;
    }

}