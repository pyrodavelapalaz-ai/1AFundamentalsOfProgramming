package practices;

//RIGHT-ANGLE TRIANGLE

import java.util.Scanner;

public class LP3 {
    public static void main(String[] args) {

        Scanner triangle = new Scanner(System.in);

        int size = triangle.nextInt();

        for(int row = 1; row <= size; row++) {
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
    for (int col = 1; col <= row; col++) {
        System.out.print("o");
    }

    System.out.println();
}
 */