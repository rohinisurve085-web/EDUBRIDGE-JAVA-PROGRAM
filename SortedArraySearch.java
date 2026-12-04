public class SortedArraySearch {
    public static void main(String[] args) {
        int[] values = {5, 15, 25, 35, 45, 55, 65};
        int target = 45;

        int left = 0;
        int right = values.length - 1;
        int result = -1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (values[middle] == target) {
                result = middle;
                break;
            } else if (values[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        if (result >= 0) {
            System.out.println("Value found at position: " + result);
        } else {
            System.out.println("Value was not found.");
        }
    }
}
