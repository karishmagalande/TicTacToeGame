# Tic Tac Toe vs Computer

A console Tic Tac Toe game in Java. You play X against the computer, which plays 0. You enter a row and a column from 0 to 2 for each move.

## How the computer plays

On each turn the computer follows these rules in order:

1. **Win.** If it has two in a line and the third square is free, it takes that square.
2. **Block.** If you have two in a line and the third square is free, it takes that square.
3. **Best square.** Otherwise it takes the free square that lies on the most winning lines. The center is on 4 lines, each corner on 3, and each edge on 2.

These rules are a fixed strategy, not a full game tree search, so the computer reacts to the current board without looking further ahead.

The game also:
- checks all 8 winning lines (3 rows, 3 columns, 2 diagonals) after every move
- declares a draw when the board is full
- asks again if you pick a square that is taken or outside the board

## Run it

```bash
javac TTc.java
java TTc
```

## Example game

```
User: (0,0)        Computer:          User: (2,2)        Computer:
X  -  -            X  -  -            X  -  -            X  -  0
-  -  -            -  0  -            -  0  -            -  0  -
-  -  -            -  -  -            -  -  X            -  -  X

User: (1,0)        Computer:
X  -  0            X  -  0
X  0  -            X  0  -
-  -  X            0  -  X
                   Computer Won
```

The computer takes the center first, then a corner. That gives it two in the anti-diagonal, and it completes the line on its next turn.
