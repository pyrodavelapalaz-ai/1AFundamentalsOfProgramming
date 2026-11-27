package practices;

//TRIANGLE

public class loopingPractice {
    public static void main(String[] args) {
        int size = 5;

        for(int row = 1; row <= size; row++) {
            for(int space = 1; space <= size - row; space++) {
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

        for (int row = 1; row <= size; row++) {
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= (2 * row - 1); col++) {
                System.out.print("o");
            }
            System.out.println();
        }
 */
