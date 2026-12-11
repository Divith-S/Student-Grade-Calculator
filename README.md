# Student Grade Calculator

A simple console-based Java project that takes a student's marks and generates a report card with total, average, highest, lowest, grade, and pass/fail result.

## Concepts used
- Classes and objects (OOP)
- Arrays
- Loops and conditionals
- Input validation with `Scanner`
- Formatted output with `printf`

## Grading scale
| Average | Grade |
|---------|-------|
| 90+     | O     |
| 80-89   | A+    |
| 70-79   | A     |
| 60-69   | B     |
| 50-59   | C     |
| below 50| F     |

A student fails if any single subject is below 40.

## Run it
```bash
javac -d out src/*.java
java -cp out Main
```
