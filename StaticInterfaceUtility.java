interface NumberTools {
    static int cube(int value) {
        return value * value * value;
    }
}

public class StaticInterfaceUtility {
    public static void main(String[] args) {
        int number = 4;
        System.out.println("Cube of " + number + " = " + NumberTools.cube(number));
    }
}
