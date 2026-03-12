# Java Toy Language Interpreter

A robust, concurrent, and high-performance interpreter for a custom programming language, built from the ground up in Java. This project simulates a complete language runtime, featuring advanced memory management, multi-threaded execution, and a graphical debugger.

## 🚀 Key Features

- **Interpreter Engine**: Implements the Interpreter design pattern to execute a custom instruction set (Assignments, Loops, Conditionals, and more).
- **Concurrency Support**: Real-time parallel execution using Java's `ExecutorService`. Each process has its own execution stack and symbol table while sharing a central heap.
- **Reference Semantics & Garbage Collection**: Supports pointer-like reference types. Includes a custom conservative **Garbage Collector** using a fixpoint algorithm to handle complex reference chains.
- **Static Type System**: Full pre-execution type checking to ensure code correctness and safety.
- **File I/O**: Built-in support for reading and writing files via dedicated language statements.
- **Interactive GUI (JavaFX)**: A professional graphical interface for visualizing the program state, heap, stack, and output in real-time. Supports step-by-step execution for debugging.

## 🛠 Tech Stack

- **Language**: Java 21+
- **GUI Framework**: JavaFX
- **Concurrency**: `ExecutorService`, `Callable`, `Future`, `ConcurrentHashMap`
- **Build Tools**: IntelliJ IDEA / Command-line Scripts


## 🚦 Getting Started

### Prerequisites
- Java JDK 21 or higher.
- JavaFX SDK (included in this repository for convenience).

### Running the Application
To run the interpreter using the provided script on macOS/Linux:
```bash
chmod +x run.sh
./run.sh
```

## 🧠 Architectural Overview

The project follows a modular architecture:
- **Model**: Defines the Abstract Syntax Tree (AST), Program State, and Types.
- **Controller**: Manages the execution flow and the concurrent runtime.
- **Repository**: Handles program persistence and logging.
- **GUI/View**: Provides both CLI and JavaFX interfaces for user interaction.


