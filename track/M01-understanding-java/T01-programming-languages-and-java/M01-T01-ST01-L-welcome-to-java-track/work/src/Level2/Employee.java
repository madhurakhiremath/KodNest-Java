package Level2;

public class Employee {
    String name;
    double salary;

    void updateSalary(double salary) {
        this.salary = salary; 
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args){
        Employee e1 = new Employee();
        e1.name = "Madhu";
        e1.salary = 10000.00;
        e1.updateSalary(30000.00);
        e1.displayDetails();
    }
}
