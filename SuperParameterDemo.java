class StudentParent {
    String name;
    int rollno;

    StudentParent(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
}

class StudentChild extends StudentParent {
    StudentChild(String name, int rollno) {
        super(name, rollno);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll no: " + rollno);
    }
}

class SuperParameterDemo {
    public static void main(String[] args) {
        StudentChild s = new StudentChild("Rahul", 101);
        s.display();
    }
}