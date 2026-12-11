package PracticeQuestions;

public class Employee {
    int employeeId;
    String name;
    double monthlySalary;

    void calculateAnnualSalary() {
        double annualSalary = monthlySalary * 12;
        System.out.println("Employee: " + name);
        System.out.println("ID: " + employeeId);
        System.out.println("Annual Salary: " + annualSalary);
    }
}
