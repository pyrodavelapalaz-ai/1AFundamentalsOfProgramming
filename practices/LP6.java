package practices;

//UDT LS

import java.util.Scanner;

public class LP6 {
    public static void main (String[] args) {

        Scanner UDT = new Scanner(System.in);

        int size = UDT.nextInt();

        for(int row = size; row >= 1; row--) {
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
    for (int col = 1; col <= row; col++) {
        System.out.print("o");
    }

    System.out.println();
}
 */