class LibraryMember {
    void read() {
        System.out.println("The member is reading a book.");
    }
}

class StudentMember extends LibraryMember {
    void borrowBook() {
        System.out.println("The student borrowed a book.");
    }
}

public class LibraryMemberActivity {
    public static void main(String[] args) {
        StudentMember student = new StudentMember();
        student.borrowBook();
        student.read();
    }
}
