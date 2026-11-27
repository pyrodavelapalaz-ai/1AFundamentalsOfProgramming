package practices;

import java.util.Arrays;

/*
Problem 2: Class Record (2D Array)

Write a program that:
    Declares and initializes a 2D int array with the quiz scores of 3 students (rows) across 4 quizzes (columns):
        {{85, 90, 78, 92}, {88, 76, 95, 81}, {70, 82, 79, 91}}
        Prints the whole table using Arrays.deepToString().
        Uses nested loops to compute and print each student’s average.
        Prints the student with the highest average.
        Prints the class average of all scores.

    Expected output
        [[85, 90, 78, 92], [88, 76, 95, 81], [70, 82, 79, 91]]
        Student 1 average: 86.25
        Student 2 average: 85.00
        Student 3 average: 80.50
        Highest average: Student 1 (86.25)
        Class average: 83.92
 */

public class AP2 {
    public static void main(String[] args) {
        // 1. Declare and initialize the 2D array (rows = students, columns = quizzes)
        int[][] scores = {
                {85, 90, 78, 92},
                {88, 76, 95, 81},
                {70, 82, 79, 91}
        };

        // 2. Print the whole table
        System.out.println(Arrays.deepToString(scores));

        int classTotal = 0;      // sum of every score in the table
        int classCount = 0;      // how many scores there are in total
        double highestAverage = -1;
        int highestStudent = 0;

        // 3. Outer loop = each student (row), inner loop = each quiz (column)
        for (int i = 0; i < scores.length; i++) {
            int studentSum = 0;

            for (int j = 0; j < scores[i].length; j++) {
                studentSum += scores[i][j];
            }

            double average = (double) studentSum / scores[i].length;
            System.out.printf("Student %d average: %.2f%n", i + 1, average);

            // Keep running totals for the class average
            classTotal += studentSum;
            classCount += scores[i].length;

            // 4. Track the student with the highest average
            if (average > highestAverage) {
                highestAverage = average;
                highestStudent = i;
            }
        }

        System.out.printf("Highest average: Student %d (%.2f)%n", highestStudent + 1, highestAverage);

        // 5. Class average of all scores
        double classAverage = (double) classTotal / classCount;
        System.out.printf("Class average: %.2f%n", classAverage);
    }
}
