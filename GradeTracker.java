import java.util.Scanner;

/**
 * GradeTracker class: collects data for two students, creates student
 * objects, displays their reports, and shows who has the higher average.
 */
public class GradeTracker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student[] students = new Student[2];   // array to hold two Student objects

        // Collect information for each student
        for (int i = 0; i < students.length; i++) {
            System.out.println("Enter information for student " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Student ID: ");
            int id = Integer.parseInt(input.nextLine());

            double[] scores = new double[3];
            for (int j = 0; j < scores.length; j++) {
                // Keep asking until the score is between 0 and 100
                do {
                    System.out.print("Score " + (j + 1) + " (0-100): ");
                    scores[j] = Double.parseDouble(input.nextLine());
                    if (scores[j] < 0 || scores[j] > 100) {
                        System.out.println("Invalid score. Please try again.");
                    }
                } while (scores[j] < 0 || scores[j] > 100);
            }

            // Create the Student object and store it in the array
            students[i] = new Student(name, id, scores);
            System.out.println();
        }

        // Display a report for each student
        for (int i = 0; i < students.length; i++) {
            students[i].displayReport();
        }

        // Compare averages and display the result
        double avg1 = students[0].calculateAverage();
        double avg2 = students[1].calculateAverage();

        if (avg1 > avg2) {
            System.out.println("Student with the higher average: " + students[0].getName());
        } else if (avg2 > avg1) {
            System.out.println("Student with the higher average: " + students[1].getName());
        } else {
            System.out.println("It's a tie! Both students have the same average.");
        }

        input.close();
    }
}