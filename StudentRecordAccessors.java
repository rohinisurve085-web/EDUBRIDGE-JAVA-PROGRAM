public class StudentRecordAccessors {
    private String studentName;
    private int semester;

    public void setStudentName(String value) {
        studentName = value;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setSemester(int value) {
        if (value >= 1 && value <= 8) {
            semester = value;
        } else {
            System.out.println("Semester must be between 1 and 8.");
        }
    }

    public int getSemester() {
        return semester;
    }

    public static void main(String[] args) {
        StudentRecordAccessors record = new StudentRecordAccessors();
        record.setStudentName("Aarav");
        record.setSemester(3);

        System.out.println("Student: " + record.getStudentName());
        System.out.println("Semester: " + record.getSemester());
    }
}
