class Employee {

    private int id;
    private String name;
    private double monthlySalary;

    static String companyName = "InnovaTechs";

    public Employee(int id, String name, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public void displayEmployeeDetails() {
        System.out.println("Comp Name: " + companyName);
        System.out.println("Emp ID: " + id);
        System.out.println("Emp Name: " + name);
        System.out.println("Mont Salary: " + monthlySalary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
        System.out.println("  ");
    }
}



public class problem5 {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Sathwik", 45000);
        Employee e2 = new Employee(102, "Anita", 55000);

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
    }
}

