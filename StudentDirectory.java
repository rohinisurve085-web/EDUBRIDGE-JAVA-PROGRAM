import java.util.Scanner;

class LearnerRecord {
    private final String usn;
    private final String name;
    private final String branch;
    private final String phone;

    LearnerRecord(String usn, String name, String branch, String phone) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.phone = phone;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("Phone: " + phone);
        System.out.println("-------------------------");
    }
}

public class StudentDirectory {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many student records? ");
        int count = input.nextInt();
        input.nextLine();

        LearnerRecord[] records = new LearnerRecord[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("USN: ");
            String usn = input.nextLine();
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("Branch: ");
            String branch = input.nextLine();
            System.out.print("Phone: ");
            String phone = input.nextLine();

            records[i] = new LearnerRecord(usn, name, branch, phone);
        }

        System.out.println("\nSTUDENT DIRECTORY");
        for (LearnerRecord record : records) {
            record.display();
        }
        input.close();
    }
}
