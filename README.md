# Console Tic Tac Toe

A simple console-based Tic Tac Toe game developed in Java using Object-Oriented Programming concepts.

## Features

* Two-player gameplay
* 3x3 game board
* Input validation
* Win detection using rows, columns, and diagonals
* Draw detection
* Object-Oriented Design

## Project Structure

```
ConsoleTicTacToe
│
├── Board.java
├── Game.java
├── Main.java
└── Move.java
```

## Classes

### Board.java

Handles:

* Board creation
* Displaying the board
* Move validation
* Win checking
* Draw checking

### Move.java

Stores the row and column values for a player's move.

### Game.java

Controls:

* Game flow
* Player turns
* User input
* Win and draw conditions

### Main.java

Entry point of the application.

## How to Run

### Compile

```bash
javac *.java
```

### Run

```bash
java Main
```

## Sample Gameplay

```
- - -
- - -
- - -

Player X
Enter Row and Column: 0 0

X - -
- - -
- - -

Player O
Enter Row and Column: 1 1

X - -
- O -
- - -
```

## Concepts Used

* Classes and Objects
* Constructors
* Arrays
* Loops
* Conditional Statements
* Methods
* Encapsulation

## Author

Kaviya Sakthivel
