class ThisKeywordMethod {
    int number;

    void setNumber(int number) {
        this.number = number;
    }

    void display() {
        System.out.println("Number = " + number);
    }

    public static void main(String[] args) {
        ThisKeywordMethod obj = new ThisKeywordMethod();

        obj.setNumber(100);
        obj.display();
    }
}