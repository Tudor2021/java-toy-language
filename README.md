# Toy Language Interpreter

[![CI](https://github.com/Tudor2021/java-toy-language/actions/workflows/ci.yml/badge.svg)](https://github.com/Tudor2021/java-toy-language/actions/workflows/ci.yml)

An interpreter for a small multi-threaded language, written in Java as university coursework. Programs are checked for type errors, then run step by step, in the console or in a JavaFX window that shows the stack, variables, heap and output after every step.

## What it does

- **Language:** variables, `if`, `while`, file reading, `print`, references (`new`, read heap, write heap) and `fork`.
- **Concurrency:** `fork` creates a new program state with its own execution stack and its own copy of the variables. The heap, output and file table are shared. Programs advance together, one statement each per step, on a pool of two threads, and the next step starts only after all of them finish.
- **Garbage collection:** before every step, a tracing collector starts from the variables of all running programs and follows references through the heap. Cells it cannot reach are freed, including chains and cycles.
- **Type checking:** the whole program is checked before it runs.

### Limits

- Each heap read or write is thread-safe on its own, but the language has no locks. Two forked programs that write the same cell in the same step can finish in either order.
- Programs are built in Java code from statement objects. There is no text parser.

## Run it

You need JDK 21 or newer and Maven.

```bash
mvn test          # unit tests
mvn javafx:run    # visual debugger
```

Console version, without Maven or JavaFX:

```bash
javac -d bin $(find src -name "*.java" -not -path "src/gui/*")
java -cp bin view.Main
```

`run.sh` also starts the visual debugger without Maven, if the [JavaFX SDK 23.0.1](https://gluonhq.com/products/javafx/) is unpacked into `javafx-sdk-23.0.1/`.

## Code

| Folder | Contents |
|---|---|
| `src/model/` | Statements, expressions, types, values and the program state |
| `src/controller/` | Execution loop and garbage collector |
| `src/repository/` | Running programs and the execution log |
| `src/view/`, `src/gui/` | Console menu and JavaFX debugger |
| `test/` | Unit tests |
