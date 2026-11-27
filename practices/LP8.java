package practices;

// HALF-DIAMOND LS

import java.util.Scanner;

public class LP8 {
    public static void main(String[] args) {

        Scanner halfDiamondLS = new Scanner(System.in);

        int size = halfDiamondLS.nextInt();

        for(int row = 1; row <= size; row++) {
            for(int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int row = size - 1; row >= 1; row--) {
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
