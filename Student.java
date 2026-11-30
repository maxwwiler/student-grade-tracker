/**
 * Student class: stores one student's name, ID, and three assignment scores,
 * and provides methods to analyze those scores.
 */
public class Student {

    // Private instance variables (data is hidden from other classes)
    private String name;
    private int studentId;
    private double[] scores;   // holds three assignment scores

    /**
     * Constructor: creates a Student object by setting the name, ID,
     * and scores that were put in.
     */
    public Student(String name, int studentId, double[] scores) {
        this.name = name;
        this.studentId = studentId;
        this.scores = scores;
    }

    /**
     * Returns the student's name so other classes (like GradeTracker)
     * can use it, since the name variable is private.
     */
    public String getName() {
        return name;
    }

    /**
     * Uses a loop to add up all scores, then returns the average.
     */
    public double calculateAverage() {
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        return sum / scores.length;
    }

    /**
     * Returns a letter grade based on the student's average.
     */
    public char getLetterGrade() {
        double average = calculateAverage();
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    /**
     * Loops through the scores array and returns the highest score.
     */
    public double findHighestScore() {
        double highest = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
        }
        return highest;
    }

    /**
     * Prints the full report: name, ID, scores, average,
     * highest score, and letter grade.
     */
    public void displayReport() {
        System.out.println("Student Grade Report");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.print("Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(" " + scores[i]);
        }
        System.out.println();
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Highest Score: " + findHighestScore());
        System.out.println("Letter Grade: " + getLetterGrade());
        System.out.println();
    }
}