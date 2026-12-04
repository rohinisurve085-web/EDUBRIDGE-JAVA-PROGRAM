public class CurrentObjectReferenceDemo {
    private int value;

    void assignValue(int value) {
        this.value = value;
    }

    void printValue() {
        System.out.println("Stored value: " + this.value);
    }

    public static void main(String[] args) {
        CurrentObjectReferenceDemo sample = new CurrentObjectReferenceDemo();
        sample.assignValue(125);
        sample.printValue();
    }
}
