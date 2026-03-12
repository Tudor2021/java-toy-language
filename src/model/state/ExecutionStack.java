package model.state;

import model.statement.Statement;

public interface ExecutionStack {

    void push(Statement statement);

    Statement pop();

    boolean isEmpty();

    String Format();

    java.util.List<Statement> getContent();
}
