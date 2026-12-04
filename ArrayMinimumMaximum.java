public class ArrayMinimumMaximum {
    public static void main(String[] args) {
        int[] measurements = {18, 7, 42, 13, 29, 4};

        int minimum = measurements[0];
        int maximum = measurements[0];

        for (int index = 1; index < measurements.length; index++) {
            if (measurements[index] < minimum) {
                minimum = measurements[index];
            }

            if (measurements[index] > maximum) {
                maximum = measurements[index];
            }
        }

        System.out.println("Minimum value: " + minimum);
        System.out.println("Maximum value: " + maximum);
    }
}
