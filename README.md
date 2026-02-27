# Formal Grammar Validator and Parser

## Project Overview
This repository contains a **Java-based tool** designed to parse, validate, and analyze formal grammars. The application ensures that a given grammar string adheres to predefined syntactic rules and extracts essential components such as the start symbol, the set of non-terminal symbols ($V_n$), and the set of terminal symbols ($V_t$).



## Core Functionalities
* **Input Versatility**: Supports grammar reading both from local files (`grammar.txt`) and direct console input.
* **Strict Validation Logic**: Implements a rule-based engine to verify the integrity of the grammar before processing.
* **Symbol Extraction**: Automatically identifies and categorizes symbols into terminal and non-terminal sets using **TreeSet** for natural ordering.
* **Production Formatting**: Transforms raw input strings into human-readable production rules ($A \rightarrow \alpha$).

## Grammar Syntax Rules
To be considered valid by the parser, the input must follow these specific constraints:
1. **Axiom Definition**: The first symbol of the first production must be the start symbol (defaulting to 'S').
2. **Production Separator**: Individual rules are separated by the `$` character.
3. **Non-Terminals ($V_n$)**: Must be represented by uppercase letters (A-Z).
4. **Terminals ($V_t$)**: Must be represented by lowercase letters (a-z).
5. **Null Sequence**: The empty string (lambda) is represented by the `@` character.
6. **End of File**: The grammar must terminate with the `&` symbol.



## Technical Implementation
The project demonstrates proficient use of the **Java Standard Library**:
* **Data Structures**: Utilizes `Set<Character>` (TreeSet) to maintain unique, sorted sets of symbols and `List<String>` for ordered production management.
* **String Processing**: Employs advanced `String` manipulation and **Regular Expressions** (Regex) for parsing rules separated by special delimiters.
* **Exception Handling**: Robust `try-catch` blocks manage file I/O operations to prevent runtime crashes during data loading.
* **User Interface**: A console-based menu system facilitates interaction and real-time validation feedback.

## Setup and Usage
1. **Prerequisites**: Ensure you have **Java Development Kit (JDK)** installed.
2. **File Configuration**: Place your grammar rules in `src/grammar.txt` (e.g., `SAB$AaA$A@$Ba&`).
3. **Execution**:
   ```bash
   javac Main.java
   java Main
