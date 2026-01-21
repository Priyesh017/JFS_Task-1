# JFS TASK 1: BRANCHING & LOOPING STATEMENTS
## EXECUTION & PROBLEM GUIDE

This document outlines how to compile and execute the Java assignment and provides a categorized list of all problem statements included in the task set.

---

## 1. HOW TO RUN THE SUBMISSION

The work has been submitted in one of two formats. Please check the file structure first.

### OPTION A: Single Menu-Driven File (Recommended)
* Look for a file named `Main.java`.
* **Compile:**
    ```bash
    javac Main.java
    ```
* **Run:**
    ```bash
    java Main
    ```
* **Action:** Enter the letter (**A-F**) to test specific tasks.

### OPTION B: Separate Files
* Look for individual files like `NumberReverser.java`, `PatternGenerator.java`, etc.
* You must compile and run each file individually.

---

## 2. PROBLEM STATEMENT CATEGORIES

### TASK A: Loop Range Printer
Write a program to print the numbers from **10 to 50** using a loop (preferably a `while` loop).

### TASK B: Sign Checker
Write a program that takes a number as input and determines whether the number is **Negative** or **Positive**.

### TASK C: Number Reverser
Write a program to reverse a given number using loops.
* **Example:** Input `123` -> Output `321`

### TASK D: Minimum Finder
Write a Java program to accept three numbers and find the **smallest** number among them.

### TASK E: Discount Calculator
Write a Java program that takes the "Purchase Amount" as input and calculates the "Final Payable Amount" after applying a discount based on the following rules:

1.  If Amount is **less than 500**:
    * No discount is applied.
2.  If Amount is **between 500 and 1000** (inclusive):
    * A **10%** discount is applied.
3.  If Amount is **greater than 1000**:
    * A **20%** discount is applied.

### TASK F: Pattern Generator
Write a program to print the following specific pattern:

```text
5 5 5 5 5
5 4 4 4 4
5 4 3 3 3
5 4 3 2 2
5 4 3 2 1