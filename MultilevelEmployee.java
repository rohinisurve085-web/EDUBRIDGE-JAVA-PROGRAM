class Person {
    String name;

    void setName(String name) {
        this.name = name;
    }
}

class Employee extends Person {
    int employeeId;

    void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}

class Department extends Employee {
    String department;

    void setDepartment(String department) {
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
    }
}

class MultilevelEmployee {
    public static void main(String[] args) {
        Department d = new Department();

        d.setName("Priya");
        d.setEmployeeId(101);
        d.setDepartment("IT");

        d.display();
    }
}