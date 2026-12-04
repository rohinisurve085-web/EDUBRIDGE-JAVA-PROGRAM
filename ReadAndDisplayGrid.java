import java.util.Scanner;

public class ReadAndDisplayGrid {
    public static void main(String[] args) {
        int[][] grid = new int[2][2];

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter four integers for the 2 x 2 grid:");

            for (int row = 0; row < grid.length; row++) {
                for (int column = 0; column < grid[row].length; column++) {
                    grid[row][column] = input.nextInt();
                }
            }

            System.out.println("You entered:");
            for (int[] row : grid) {
                for (int value : row) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }
        }
    }
}
