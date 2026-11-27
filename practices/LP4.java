package practices;

//MIRRORED TRIANGLE

import java.util.Scanner;

public class LP4 {
    public static void main(String[] args) {

        Scanner invRT = new Scanner(System.in);

        int size = invRT.nextInt();

        for(int row = 1; row <= size; row++) {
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

for (int row = 1; row <= size; row++) {

    for (int space = 1; space <= size - row; space++) {
        System.out.print(" ");
    }

    for (int col = 1; col <= row; col++) {
        System.out.print("o");
    }

    System.out.println();
}

 */