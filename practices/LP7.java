package practices;

// HALF-DIAMOND RS

import java.util.Scanner;

public class LP7 {
    public static void main(String[] args) {

        Scanner halfDiamond = new Scanner(System.in);

        int size = halfDiamond.nextInt();

        for(int row = 1; row <= size; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int row = size - 1; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
