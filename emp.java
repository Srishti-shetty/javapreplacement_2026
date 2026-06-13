import java.util.Scanner;

class Employee {

    private int id;
    private String name;
    private double salary;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class emp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();

        System.out.print("Enter Employee ID: ");
        e.setId(sc.nextInt());

        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        e.setName(sc.nextLine());

        System.out.print("Enter Employee Salary: ");
        e.setSalary(sc.nextDouble());

        System.out.println("\nEmployee Details");
        System.out.println("ID: " + e.getId());
        System.out.println("Name: " + e.getName());
        System.out.println("Salary: " + e.getSalary());
    }
}