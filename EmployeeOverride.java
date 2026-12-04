class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {
    @Override
    void work() {
        System.out.println("Developer is writing code");
    }
}

class EmployeeOverride {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.work();
    }
}