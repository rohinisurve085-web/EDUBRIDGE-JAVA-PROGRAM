public class ParityCounter {
    public static void main(String[] args) {
        int[] numbers = {7, 12, 19, 24, 31, 40};
        int evenCount = 0;
        int oddCount = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Count of even values: " + evenCount);
        System.out.println("Count of odd values: " + oddCount);
    }
}
