package LAB_FINALS;

// I-import ang Arrays class mula sa java.util package para magamit ang Arrays.deepToString()
import java.util.Arrays;

/*
Task: Write a Java program that accomplishes the following:
    Declare and initialize a 2D String array named seats using the following data:
        Row 1: "Alice", "Bob", "Charlie"
        Row 2: "David", "Emma", "Frank"
    Access and print the name of the person sitting in the second row, third column (Frank) by using the correct row and column indices.
    Replace "Bob" with "Vacant" in the array.
    Import java.util.Arrays and use the Arrays.deepToString() method to print the entire seating arrangement in one line.
 */


public class Assignment_Arrays_Problem2 {
    public static void main(String[] args) {

        // Gumawa at mag-initialize ng 2D String array na "seats" (2 rows, 3 columns)
        String[][] seats = {
                // Row 1 (index 0): ang mga nakaupo sa unang hanay
                {"Alice", "Bob", "Charlie"},
                // Row 2 (index 1): ang mga nakaupo sa ikalawang hanay
                {"David", "Emma", "Frank"}
        };

        // Kunin at i-print ang nasa row 2, column 3 gamit ang indices [1][2]
        System.out.println("Second Row, Third Column: " + seats[1][2]);

        // Palitan ang "Bob" (row 1, column 2 o index [0][1]) ng "Vacant"
        seats[0][1] = "Vacant";

        // I-print ang buong seating arrangement sa isang linya gamit ang Arrays.deepToString()
        System.out.println(Arrays.deepToString(seats));
    }
}
