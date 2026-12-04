public class TransposeOfGrid {
    public static void main(String[] args) {
        int[][] grid = {
            {2, 4, 6},
            {8, 10, 12},
            {14, 16, 18}
        };

        System.out.println("Transposed grid:");
        for (int column = 0; column < grid[0].length; column++) {
            for (int row = 0; row < grid.length; row++) {
                System.out.print(grid[row][column] + " ");
            }
            System.out.println();
        }
    }
}
