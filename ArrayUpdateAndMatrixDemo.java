public class ArrayUpdateAndMatrixDemo {
    public static void main(String[] args) {
        int[] scores = {12, 24, 36, 48, 60};

        System.out.println("First score: " + scores[0]);
        scores[2] = 99;

        System.out.print("Updated scores: ");
        for (int score : scores) {
            System.out.print(score + " ");
        }

        int[][] grid = {
            {2, 4, 6},
            {1, 3, 5}
        };

        System.out.println("\\nMatrix:");
        for (int[] row : grid) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
