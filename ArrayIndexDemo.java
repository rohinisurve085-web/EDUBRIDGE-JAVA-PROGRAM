class ArrayIndexDemo {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        System.out.println("First element:" + arr[0]);

        arr[2] = 100;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        int matrix[][] = {
            {1, 2},
            {3, 4}
        };

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}