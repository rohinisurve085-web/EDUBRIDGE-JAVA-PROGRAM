public class MarksSummary {
    public static void main(String[] args) {
        int[] marks = {72, 85, 68, 91, 84};
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = (double) total / marks.length;

        System.out.println("Total marks = " + total);
        System.out.printf("Average marks = %.2f%n", average);
    }
}
