# Sudoku Solver

A Java program that solves 9x9 Sudoku puzzles using backtracking and polymorphism.
Built for my AP Computer Science A midyear project (junior year of high school).

## How it works
The board is made of `Cell` objects (`SolvedCell`, `UnsolvedCell`, `WorkingCell`), and the solver uses iterative backtracking:
- For each empty cell, it computes the numbers that don't conflict with its row, column, or box.
- It tries the first candidate and moves to the next cell.
- If a cell has no candidates left, it backs up and tries the next candidate in the previous cell.
- If it backs up past the first cell, the puzzle is unsolvable.
- If it moves past the last cell, the puzzle is solved.

## Running it
1. Compile: `javac *.java`
2. Run: `java Main`
3. Follow the instructions printed into the terminal.

## Notes
All code was written by me. No AI assistance was used.
