package practices;

//DIAMOND

import java.util.Scanner;

public class LP2 {
    public static void main(String[] args) {

        Scanner diamond = new Scanner(System.in);

        int size = diamond.nextInt();

        for(int row = 1; row <= size; row++) {
            for(int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= (2 * row - 1); col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int row = size - 1; row >= 1; row--) {
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= (2 * row - 1); col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


/*
int size = 5;

// Upper half, including the middle row
for (int row = 1; row <= size; row++) {

    for (int space = 1; space <= size - row; space++) {
        System.out.print(" ");
    }

    for (int col = 1; col <= 2 * row - 1; col++) {
        System.out.print("o");
    }

    System.out.println();
}

// Lower half, excluding the middle row
for (int row = size - 1; row >= 1; row--) {

    for (int space = 1; space <= size - row; space++) {
        System.out.print(" ");
    }

    for (int col = 1; col <= 2 * row - 1; col++) {
        System.out.print("o");
    }

    System.out.println();
 */