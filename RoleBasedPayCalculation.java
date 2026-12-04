class TeamMember {
    double monthlyPay;

    void showPay() {
        System.out.println("General team member pay details.");
    }
}

class Tester extends TeamMember {
    @Override
    void showPay() {
        monthlyPay = 42000;
        System.out.println("Tester monthly pay: Rs. " + monthlyPay);
    }
}

class ProjectLead extends TeamMember {
    @Override
    void showPay() {
        monthlyPay = 68000;
        System.out.println("Project lead monthly pay: Rs. " + monthlyPay);
    }
}

public class RoleBasedPayCalculation {
    public static void main(String[] args) {
        TeamMember tester = new Tester();
        TeamMember lead = new ProjectLead();

        tester.showPay();
        lead.showPay();
    }
}
