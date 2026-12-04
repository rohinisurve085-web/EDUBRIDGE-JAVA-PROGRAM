class StaffMember {
    void performTask() {
        System.out.println("A staff member is completing assigned work.");
    }
}

class SoftwareEngineer extends StaffMember {
    @Override
    void performTask() {
        System.out.println("The software engineer is testing an application.");
    }
}

public class StaffWorkPolymorphism {
    public static void main(String[] args) {
        StaffMember member = new SoftwareEngineer();
        member.performTask();
    }
}
