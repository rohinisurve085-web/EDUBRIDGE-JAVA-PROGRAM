public class HandleDifferentErrors {
    public static void main(String[] args) {
        try {
            int[] values = {3, 6, 9};
            System.out.println(values[8]);
        } catch (NullPointerException error) {
            System.out.println("A required object is missing.");
        } catch (ArrayIndexOutOfBoundsException error) {
            System.out.println("The requested position is outside the array.");
        } catch (Exception error) {
            System.out.println("An unexpected problem occurred.");
        }
    }
}
