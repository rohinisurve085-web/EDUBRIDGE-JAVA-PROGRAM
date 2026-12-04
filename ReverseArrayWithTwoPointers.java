public class ReverseArrayWithTwoPointers {
    public static void main(String[] args) {
        int[] values = {14, 28, 42, 56, 70};

        int start = 0;
        int end = values.length - 1;

        while (start < end) {
            int saved = values[start];
            values[start] = values[end];
            values[end] = saved;

            start++;
            end--;
        }

        System.out.println("Array after reversing:");
        for (int value : values) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
