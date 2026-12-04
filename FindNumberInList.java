public class FindNumberInList {
    public static void main(String[] args) {
        int[] data = {14, 28, 42, 56, 70, 84};
        int searchValue = 56;
        int position = -1;

        for (int index = 0; index < data.length; index++) {
            if (data[index] == searchValue) {
                position = index;
                break;
            }
        }

        if (position >= 0) {
            System.out.println("Number located at index " + position);
        } else {
            System.out.println("Number is not present in the list.");
        }
    }
}
