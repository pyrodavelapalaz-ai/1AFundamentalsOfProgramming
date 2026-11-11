package LAB_FINALS;

/*
Task: Write a Java program that accomplishes the following:
    Declare and instantiate a 1D double array named temperatures that can hold exactly 5 elements.
    Assign the following values to the array using their specific indexes: 32.5, 34.0, 31.8, 33.2, and 35.1.
    Use a standard for loop and the .length property to print each temperature to the console.
    Update the temperature for the third day (index 2) from 31.8 to 32.0.
    Print the updated temperature for the third day to the console.
 */

public class Assignment_Arrays_Problem1 {
        public static void main(String[] args) {

        // Gumawa ng double array na "temperatures" na may 5 slots
        double[] temperatures = new double[5];

        // Ilagay ang 32.5 sa index 0 (Day 1)
        temperatures[0] = 32.5;
        // Ilagay ang 34.0 sa index 1 (Day 2)
        temperatures[1] = 34.0;
        // Ilagay ang 31.8 sa index 2 (Day 3)
        temperatures[2] = 31.8;
        // Ilagay ang 33.2 sa index 3 (Day 4)
        temperatures[3] = 33.2;
        // Ilagay ang 35.1 sa index 4 (Day 5)
        temperatures[4] = 35.1;

        // Standard for loop: magsisimula sa i = 0 at hihinto kapag i ay hindi na mas maliit sa haba ng array
        for (int day = 0; day < temperatures.length; day++) {
            // I-print ang bawat temperatura; (i + 1) para magsimula ang day number sa 1
            System.out.println("Day " + (day + 1) + ": " + temperatures[day]);
        }

        // I-update ang temperatura ng ikatlong araw (index 2) mula 31.8 patungong 32.0
        temperatures[2] = 32.0;

        // I-print ang bagong temperatura ng ikatlong araw
        System.out.println("Updated temperature for Day 3: " + temperatures[2]);

    }
}
