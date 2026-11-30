# Student Grade Tracker

Java console app that collects three scores for two students, then reports each student's average, highest score, and letter grade.

## Classes
- `Student`: stores name, ID, and scores; calculates average, highest score, and letter grade
- `GradeTracker`: reads input with Scanner, validates scores (0-100), and compares the two averages

- ## Grading Scale
| Average | Grade |
|---------|-------|
| 90-100  | A     |
| 80-89.99 | B    |
| 70-79.99 | C    |
| 60-69.99 | D    |
| Below 60 | F    |

## Run It
  javac *.java
  java GradeTracker
