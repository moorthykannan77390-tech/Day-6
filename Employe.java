
import java.util.Scanner;

class Employee {
    private String name;
    private String id;
    private int salary;

    Employee(String name, String id, int salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void display(String role, int allowance, int bonus) {
        int total = salary + allowance + bonus;

        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Role: " + role);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Allowance: " + allowance);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + total);
    }
}

public class Employe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();
        String name = sc.nextLine();
        String id = sc.nextLine();
        int salary = sc.nextInt();

        int allowance = sc.nextInt();
        int bonus = 0;

        if (role.equalsIgnoreCase("JavaDeveloper")) {
            sc.nextLine();
            String skill = sc.nextLine();
            bonus = sc.nextInt();
            System.out.println("Skill Level: " + skill);
        }
        else if (role.equalsIgnoreCase("PythonDeveloper")) {
            bonus = sc.nextInt();
        }

        Employee emp = new Employee(name, id, salary);

        emp.display(role, allowance, bonus);

        sc.close();
    }
}
