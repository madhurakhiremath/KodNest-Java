package PracticeQuestions;

public class EmployeeMain {
    public static void main(String[] args){
        Employee emp1 = new Employee();
        emp1.employeeId = 111;
        emp1.name = "Madhura";
        emp1.monthlySalary = 90000;

        emp1.calculateAnnualSalary();
    }
}
