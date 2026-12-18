# Art Exhibition Management (Assignment 1, topic 23)

Java console project for the course **CS 2155 Object-Oriented Programming (Java)**.

## Subject area
Art Exhibition Management: **Artwork**, **Artist**, **Gallery**.

## Classes
| Class | Purpose |
|-------|---------|
| `Artist`  | Person who creates artworks (name, country, birth year, auto id) |
| `Artwork` | A work of art (title, artist, year, price, on display or not) |
| `Gallery` | Holds an exhibition: stores artworks, counts, searches, totals |
| `Main`    | Creates objects, prints them, compares them |

## What is implemented
- classes with constructors (including constructor chaining with `this(...)`)
- private attributes, getters and setters (with validation)
- methods (`totalValue`, `mostExpensive`, `countByArtist`, `isOlderThan`, ...)
- `static` counter for ids, `toString()`, `equals()` / `hashCode()`
- objects created in `main`, printed to console and compared

## How to run
1. Open the folder in IntelliJ IDEA (File -> Open).
2. Open `src/Main.java` and press the green Run button.

Or from the terminal (JDK required):
```
cd src
javac *.java
java Main
```

Author: <your name>, group <your group>
