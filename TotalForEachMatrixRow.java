public class TotalForEachMatrixRow {
    public static void main(String[] args) {
        int[][] table = {
            {3, 6, 9},
            {2, 4, 8},
            {5, 10, 15}
        };

        for (int row = 0; row < table.length; row++) {
            int rowTotal = 0;

            for (int column = 0; column < table[row].length; column++) {
                rowTotal += table[row][column];
            }

            System.out.println("Total of row " + (row + 1) + ": " + rowTotal);
        }
    }
}
