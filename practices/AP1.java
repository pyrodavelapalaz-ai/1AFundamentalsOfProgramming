package practices;

import java.util.Arrays;

import java.util.Scanner;

/*
Problem 1: Quiz Score Analyzer

Write a program that:
    Declares an int array that can hold 10 quiz scores.
    Uses a for loop to ask the user to enter each score and store it in the array.
    Prints the whole array using Arrays.toString().
    Computes and prints the sum, average, highest score (with its index) and lowest score (with its index).
    Counts and prints how many scores are above the average.

Sample run (input: 85 92 78 90 66 100 74 88 95 81)
    Scores: [85, 92, 78, 90, 66, 100, 74, 88, 95, 81]
    Sum: 849
    Average: 84.9
    Highest: 100 (index 5)
    Lowest: 66 (index 4)
    Scores above average: 6
 */

public class AP1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Declare an int array that can hold 10 quiz scores
        int[] scores = new int[10];

        // 2. Ask the user for each score and store it in the array
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score " + (i + 1) + ": ");
            scores[i] = sc.nextInt();
        }

        // 3. Print the whole array
        System.out.println("Scores: " + Arrays.toString(scores));

        // 4. Compute sum, highest and lowest (tracking their indexes)
        int sum = 0;
        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];

            if (scores[i] > scores[highestIndex]) {
                highestIndex = i;
            }
            if (scores[i] < scores[lowestIndex]) {
                lowestIndex = i;
            }
        }

        // (double) makes the division keep its decimal part
        double average = (double) sum / scores.length;

        // 5. Count how many scores are above the average
        int aboveAverage = 0;
        for (int score : scores) {
            if (score > average) {
                aboveAverage++;
            }
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest: " + scores[highestIndex] + " (index " + highestIndex + ")");
        System.out.println("Lowest: " + scores[lowestIndex] + " (index " + lowestIndex + ")");
        System.out.println("Scores above average: " + aboveAverage);

        sc.close();
    }
}