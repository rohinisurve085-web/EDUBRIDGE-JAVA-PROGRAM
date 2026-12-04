class PersonInfo {
    String fullName;
    int registerNumber;

    PersonInfo(String fullName, int registerNumber) {
        this.fullName = fullName;
        this.registerNumber = registerNumber;
    }
}

class CollegeStudent extends PersonInfo {
    CollegeStudent(String fullName, int registerNumber) {
        super(fullName, registerNumber);
    }

    void displayInfo() {
        System.out.println("Name: " + fullName);
        System.out.println("Register number: " + registerNumber);
    }
}

public class ParentConstructorDemo {
    public static void main(String[] args) {
        CollegeStudent student = new CollegeStudent("Aarav", 214);
        student.displayInfo();
    }
}
