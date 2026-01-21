# Java Shopping Cart Program

A robust command-line application developed in Java that simulates a retail transaction engine. This project focuses on **Input Stream management** and **data type synchronization** within the JVM ecosystem, allowing for precise calculation of item totals with dynamic pluralization.

## Technical Implementation

The project demonstrates fundamental Java programming and JVM concepts, including:

* **Scanner Buffer Synchronization:** Managing the transition between numerical (`nextInt`, `nextDouble`) and string (`nextLine`) inputs to prevent stream skipping—a critical skill for handling `System.in`.
* **Dynamic String Manipulation:** Implementing conditional logic to handle pluralization, demonstrating an understanding of **String Immutability** and Heap allocation.
* **Memory Scoping:** Utilizing strictly typed local variables (`double`, `int`, `char`) to ensure memory efficiency within the Stack frame.
* **Resource Management:** Ensuring system stability by explicitly closing the `Scanner` object to release the underlying file descriptor (stdin).



---

## How to Compile and Run

Ensure you have a **JDK (Java Development Kit)** installed on your Fedora system.

1.  **Compile the source code into Bytecode:**
    ```bash
    javac Main.java
    ```

2.  **Execute the program on the JVM:**
    ```bash
    java Main
    ```

---

## Architecture Overview

This application bridges the gap between raw console input and formatted data output. By manually handling the "newline trap" inherent in the `Scanner` class, it ensures a seamless user experience. 



**Key Features:**
- Real-time totalization.
- Automatic pluralization for quantities greater than one.
- Clean, formatted CLI summary output.
