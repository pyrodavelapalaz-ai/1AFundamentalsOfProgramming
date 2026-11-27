package practices;

//HEART

import java.util.Scanner;

public class LP9 {
    public static void main(String[] args) {

        Scanner heart = new Scanner(System.in);

        for (int row = 1; row <= 6; row++) {
            for (int col = 1; col <= 7; col++) {

                if ((row == 1 && (col == 2 || col == 3 || col == 5 || col == 6)) ||
                        (row == 2 || row == 3) ||
                        (row == 4 && col >= 2 && col <= 6) ||
                        (row == 5 && col >= 3 && col <= 5) ||
                        (row == 6 && col == 4)) {

                    System.out.print("o");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
