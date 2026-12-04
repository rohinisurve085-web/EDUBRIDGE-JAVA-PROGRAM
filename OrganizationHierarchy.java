class Human {
    String fullName;

    void assignName(String value) {
        fullName = value;
    }
}

class Worker extends Human {
    int staffNumber;

    void assignStaffNumber(int value) {
        staffNumber = value;
    }
}

class TeamLead extends Worker {
    String teamName;

    void assignTeam(String value) {
        teamName = value;
    }

    void printDetails() {
        System.out.println("Name: " + fullName);
        System.out.println("Staff number: " + staffNumber);
        System.out.println("Team: " + teamName);
    }
}

public class OrganizationHierarchy {
    public static void main(String[] args) {
        TeamLead lead = new TeamLead();
        lead.assignName("Meera");
        lead.assignStaffNumber(214);
        lead.assignTeam("Quality Assurance");
        lead.printDetails();
    }
}
