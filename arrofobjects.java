import java.util.Scanner;

class Employee {
    int empno;
    String empname;
    double salary;

    void display() {
        System.out.println("Employee Number : " + empno);
        System.out.println("Employee Name   : " + empname);
        System.out.println("Employee Salary : " + salary);
    }
}

public class arrofobjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();

        Employee[] newarr = new Employee[n];

        for (int i = 0; i < n; i++) {
            newarr[i] = new Employee();

            System.out.println("\nEnter details for employee " + (i + 1));

            System.out.print("Employee number: ");
            newarr[i].empno = sc.nextInt();
            sc.nextLine();  // consume newline

            System.out.print("Employee name: ");
            newarr[i].empname = sc.nextLine();

            System.out.print("Employee Salary: ");
            newarr[i].salary = sc.nextDouble();
        }

        System.out.print("\nEnter the employee number to search: ");
        int searchNo = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (newarr[i].empno == searchNo) {
                System.out.println("\nEmployee found:");
                newarr[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found");
        }

        sc.close();
    }
}

