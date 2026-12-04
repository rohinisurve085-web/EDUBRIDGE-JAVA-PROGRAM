class Employee {
    double salary;

    void calculateSalary() {
        System.out.println("Calculating Employee Salary");
    }
}

class Developer extends Employee {
    void calculateSalary() {
        salary = 50000;
        System.out.println("Calculating Developer Salary: " + salary);
    }
}

class Manager extends Employee {
    void calculateSalary() {
        salary = 70000;
        System.out.println("Calculating Manager Salary: " + salary);
    }
}

class SalaryOverrideDemo {
    public static void main(String[] args) {
        Developer d = new Developer();
        Manager m = new Manager();

        d.calculateSalary();
        m.calculateSalary();
    }
}