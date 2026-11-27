package practices;

//UDT RS

import java.util.Scanner;

public class LP5 {
    public static void main (String[] args) {

        Scanner UDIRT = new Scanner(System.in);

        int size = UDIRT.nextInt();

        for(int row = size; row >= 1; row--) {
            for(int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*

int size = 5;

for (int row = size; row >= 1; row--) {

    for (int space = 1; space <= size - row; space++) {
        System.out.print(" ");
    }
    for (int col = 1; col <= row; col++) {
        System.out.print("o");
    }

    System.out.println();
}

 */