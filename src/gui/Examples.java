package gui;

import model.expression.*;
import model.statement.*;
import model.type.*;
import model.value.BoolValue;
import model.value.IntValue;
import model.value.StringValue;

import java.util.ArrayList;
import java.util.List;

public class Examples {
        public static Example[] getExamples() {
                Statement ex1 = new CompoundStatement(
                                new VarDeclStatement(new IntType(), "v"),
                                new CompoundStatement(
                                                new AssignmentStatement(new ConstantExpression(new IntValue(2)), "v"),
                                                new PrintStatement(new VariableExpression("v"))));

                Statement ex2 = new CompoundStatement(
                                new VarDeclStatement(new IntType(), "a"),
                                new CompoundStatement(
                                                new VarDeclStatement(new IntType(), "b"),
                                                new CompoundStatement(
                                                                new AssignmentStatement(
                                                                                new ArithmeticExpression('+',
                                                                                                new ConstantExpression(
                                                                                                                new IntValue(2)),
                                                                                                new ArithmeticExpression(
                                                                                                                '*',
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(3)),
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(5)))),
                                                                                "a"),
                                                                new CompoundStatement(
                                                                                new AssignmentStatement(
                                                                                                new ArithmeticExpression(
                                                                                                                '+',
                                                                                                                new VariableExpression(
                                                                                                                                "a"),
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(1))),
                                                                                                "b"),
                                                                                new PrintStatement(
                                                                                                new VariableExpression(
                                                                                                                "b"))))));

                Statement ex3 = new CompoundStatement(
                                new VarDeclStatement(new BoolType(), "a"),
                                new CompoundStatement(
                                                new VarDeclStatement(new IntType(), "v"),
                                                new CompoundStatement(
                                                                new AssignmentStatement(
                                                                                new ConstantExpression(
                                                                                                new BoolValue(true)),
                                                                                "a"),
                                                                new CompoundStatement(
                                                                                new IfStatement(
                                                                                                new VariableExpression(
                                                                                                                "a"),
                                                                                                new AssignmentStatement(
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(2)),
                                                                                                                "v"),
                                                                                                new AssignmentStatement(
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(3)),
                                                                                                                "v")),
                                                                                new PrintStatement(
                                                                                                new VariableExpression(
                                                                                                                "v"))))));

                Statement ex4 = new CompoundStatement(
                                new VarDeclStatement(new StringType(), "varf"),
                                new CompoundStatement(
                                                new AssignmentStatement(
                                                                new ConstantExpression(new StringValue("test.in")),
                                                                "varf"),
                                                new CompoundStatement(
                                                                new OpenRFileStatement(new VariableExpression("varf")),
                                                                new CompoundStatement(
                                                                                new VarDeclStatement(new IntType(),
                                                                                                "varc"),
                                                                                new CompoundStatement(
                                                                                                new ReadFileStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "varf"),
                                                                                                                "varc"),
                                                                                                new CompoundStatement(
                                                                                                                new PrintStatement(
                                                                                                                                new VariableExpression(
                                                                                                                                                "varc")),
                                                                                                                new CompoundStatement(
                                                                                                                                new ReadFileStatement(
                                                                                                                                                new VariableExpression(
                                                                                                                                                                "varf"),
                                                                                                                                                "varc"),
                                                                                                                                new CompoundStatement(
                                                                                                                                                new PrintStatement(
                                                                                                                                                                new VariableExpression(
                                                                                                                                                                                "varc")),
                                                                                                                                                new CloseRFileStatement(
                                                                                                                                                                new VariableExpression(
                                                                                                                                                                                "varf"))))))))));

                Statement ex5 = new CompoundStatement(
                                new VarDeclStatement(new IntType(), "a"),
                                new CompoundStatement(
                                                new VarDeclStatement(new IntType(), "b"),
                                                new CompoundStatement(
                                                                new AssignmentStatement(new ConstantExpression(
                                                                                new IntValue(10)), "a"),
                                                                new CompoundStatement(
                                                                                new AssignmentStatement(
                                                                                                new ConstantExpression(
                                                                                                                new IntValue(20)),
                                                                                                "b"),
                                                                                new IfStatement(
                                                                                                new RelationalExpression(
                                                                                                                "<",
                                                                                                                new VariableExpression(
                                                                                                                                "a"),
                                                                                                                new VariableExpression(
                                                                                                                                "b")),
                                                                                                new PrintStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "a")),
                                                                                                new PrintStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "b")))))));

                Statement ex6 = new CompoundStatement(
                                new VarDeclStatement(new RefType(new IntType()), "v"),
                                new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntValue(20))),
                                                new CompoundStatement(
                                                                new VarDeclStatement(
                                                                                new RefType(new RefType(new IntType())),
                                                                                "a"),
                                                                new CompoundStatement(
                                                                                new NewStatement("a",
                                                                                                new VariableExpression(
                                                                                                                "v")),
                                                                                new CompoundStatement(
                                                                                                new PrintStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "v")),
                                                                                                new PrintStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "a")))))));

                Statement ex7 = new CompoundStatement(
                                new VarDeclStatement(new RefType(new IntType()), "v"),
                                new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntValue(20))),
                                                new CompoundStatement(
                                                                new VarDeclStatement(
                                                                                new RefType(new RefType(new IntType())),
                                                                                "a"),
                                                                new CompoundStatement(
                                                                                new NewStatement("a",
                                                                                                new VariableExpression(
                                                                                                                "v")),
                                                                                new CompoundStatement(
                                                                                                new PrintStatement(
                                                                                                                new ReadHeapExpression(
                                                                                                                                new VariableExpression(
                                                                                                                                                "v"))),
                                                                                                new PrintStatement(
                                                                                                                new ArithmeticExpression(
                                                                                                                                '+',
                                                                                                                                new ReadHeapExpression(
                                                                                                                                                new ReadHeapExpression(
                                                                                                                                                                new VariableExpression(
                                                                                                                                                                                "a"))),
                                                                                                                                new ConstantExpression(
                                                                                                                                                new IntValue(5)))))))));

                Statement ex8 = new CompoundStatement(
                                new VarDeclStatement(new RefType(new IntType()), "v"),
                                new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntValue(20))),
                                                new CompoundStatement(
                                                                new PrintStatement(
                                                                                new ReadHeapExpression(
                                                                                                new VariableExpression(
                                                                                                                "v"))),
                                                                new CompoundStatement(
                                                                                new WriteHeapStatement("v",
                                                                                                new ConstantExpression(
                                                                                                                new IntValue(30))),
                                                                                new PrintStatement(
                                                                                                new ArithmeticExpression(
                                                                                                                '+',
                                                                                                                new ReadHeapExpression(
                                                                                                                                new VariableExpression(
                                                                                                                                                "v")),
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(5))))))));

                Statement ex9 = new CompoundStatement(
                                new VarDeclStatement(new RefType(new IntType()), "v"),
                                new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntValue(20))),
                                                new CompoundStatement(
                                                                new VarDeclStatement(
                                                                                new RefType(new RefType(new IntType())),
                                                                                "a"),
                                                                new CompoundStatement(
                                                                                new NewStatement("a",
                                                                                                new VariableExpression(
                                                                                                                "v")),
                                                                                new CompoundStatement(
                                                                                                new NewStatement("v",
                                                                                                                new ConstantExpression(
                                                                                                                                new IntValue(30))),
                                                                                                new PrintStatement(
                                                                                                                new ReadHeapExpression(
                                                                                                                                new ReadHeapExpression(
                                                                                                                                                new VariableExpression(
                                                                                                                                                                "a")))))))));

                Statement ex10 = new CompoundStatement(
                                new VarDeclStatement(new IntType(), "v"),
                                new CompoundStatement(
                                                new AssignmentStatement(new ConstantExpression(new IntValue(4)), "v"),
                                                new CompoundStatement(
                                                                new WhileStatement(
                                                                                new RelationalExpression(">",
                                                                                                new VariableExpression(
                                                                                                                "v"),
                                                                                                new ConstantExpression(
                                                                                                                new IntValue(0))),
                                                                                new CompoundStatement(
                                                                                                new PrintStatement(
                                                                                                                new VariableExpression(
                                                                                                                                "v")),
                                                                                                new AssignmentStatement(
                                                                                                                new ArithmeticExpression(
                                                                                                                                '-',
                                                                                                                                new VariableExpression(
                                                                                                                                                "v"),
                                                                                                                                new ConstantExpression(
                                                                                                                                                new IntValue(1))),
                                                                                                                "v"))),
                                                                new PrintStatement(new VariableExpression("v")))));

                Statement ex11 = new CompoundStatement(
                                new VarDeclStatement(new IntType(), "v"),
                                new CompoundStatement(
                                                new VarDeclStatement(new RefType(new IntType()), "a"),
                                                new CompoundStatement(
                                                                new AssignmentStatement(new ConstantExpression(
                                                                                new IntValue(10)), "v"),
                                                                new CompoundStatement(
                                                                                new NewStatement("a",
                                                                                                new ConstantExpression(
                                                                                                                new IntValue(22))),
                                                                                new CompoundStatement(
                                                                                                new ForkStmt(
                                                                                                                new CompoundStatement(
                                                                                                                                new WriteHeapStatement(
                                                                                                                                                "a",
                                                                                                                                                new ConstantExpression(
                                                                                                                                                                new IntValue(30))),
                                                                                                                                new CompoundStatement(
                                                                                                                                                new AssignmentStatement(
                                                                                                                                                                new ConstantExpression(
                                                                                                                                                                                new IntValue(32)),
                                                                                                                                                                "v"),
                                                                                                                                                new CompoundStatement(
                                                                                                                                                                new PrintStatement(
                                                                                                                                                                                new VariableExpression(
                                                                                                                                                                                                "v")),
                                                                                                                                                                new PrintStatement(
                                                                                                                                                                                new ReadHeapExpression(
                                                                                                                                                                                                new VariableExpression(
                                                                                                                                                                                                                "a"))))))),
                                                                                                new CompoundStatement(
                                                                                                                new PrintStatement(
                                                                                                                                new VariableExpression(
                                                                                                                                                "v")),
                                                                                                                new PrintStatement(
                                                                                                                                new ReadHeapExpression(
                                                                                                                                                new VariableExpression(
                                                                                                                                                                "a")))))))));

                return new Example[] {
                                new Example("1. int v=2; print(v)", ex1),
                                new Example("2. int a; int b; a=2+3*5; b=a+1; print(b)", ex2),
                                new Example("3. bool a; int v; a=true; if(a)v=2 else v=3; print(v)", ex3),
                                new Example("4. File operations", ex4),
                                new Example("5. Relational exp: 10<20", ex5),
                                new Example("6. Alloc heap: new(v,20); new(a,v); print(v); print(a)", ex6),
                                new Example("7. Read heap: print(rH(v)); print(rH(rH(a))+5)", ex7),
                                new Example("8. Write heap: wH(v,30); print(rH(v)+5)", ex8),
                                new Example("9. Ref Ref allocation", ex9),
                                new Example("10. While loop: v=4; while(v>0) print(v); v=v-1", ex10),
                                new Example("11. Fork: parallel execution", ex11)
                };
        }
}

class Example {
        private String description;
        private Statement statement;

        public Example(String description, Statement statement) {
                this.description = description;
                this.statement = statement;
        }

        public Statement getStatement() {
                return statement;
        }

        @Override
        public String toString() {
                return description;
        }
}
