public class StudentObjectBasics {
    String studentName;
    int studentAge;
    int score;

    void printDetails() {
        System.out.println("Student: " + studentName);
        System.out.println("Age: " + studentAge);
        System.out.println("Score: " + score);
        System.out.println();
    }

    public static void main(String[] args) {
        StudentObjectBasics first = new StudentObjectBasics();
        first.studentName = "Mira";
        first.studentAge = 19;
        first.score = 86;

        StudentObjectBasics second = new StudentObjectBasics();
        second.studentName = "Kiran";
        second.studentAge = 20;
        second.score = 91;

        first.printDetails();
        second.printDetails();
    }
}
