import java.util.Scanner;


class Employee {
    private int id;
    private String name;
    
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    
    public int getId() { return id; }
    public String getName() { return name; }



    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }

    
    public double calculateBonus() {
        return salary * 0.10;
    }


    public String getRole() {
        return "Employee";
    }

    public void display() {
        System.out.printf("%-5d %-15s %-12s %-10s %10.2f %10.2f%n",
                id, name, department, getRole(), salary, calculateBonus());
    }
}



class Manager extends Employee {
    private int teamSize;

    public Manager(int id, String name, String department, double salary, int teamSize) {
        super(id, name, department, salary);
        this.teamSize = teamSize;
    }

    
    @Override
    public double calculateBonus() {
        return getSalary() * 0.20 + (teamSize * 1000);
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}


public class EmployeeManagementSystem {

    static final int MAX = 50;
    static Employee[] employees = new Employee[MAX];   
    static int count = 0;


    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        int choice;

        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: displayAll(); break;
                case 3: searchById(); break;

                case 4: searchByName(); break;

                case 5: updateSalary(); break;

                case 6: deleteEmployee(); break;
                case 7: showHighestPaid(); break;
                case 8: System.out.println("\nThank you for using the system. Goodbye!"); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 8);



    }

    
    static void showMenu() {
        System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        System.out.println("1. Add Employee");
        System.out.println("2. Display All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Search Employee by Name");
        System.out.println("5. Update Salary");
        System.out.println("6. Delete Employee");
        System.out.println("7. Show Highest Paid Employee");
        System.out.println("8. Exit");
        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
    }


    static int readInt(String msg) {
        while (true) {



            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static double readDouble(String msg) {
        while (true) {
            System.out.print(msg);



            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }



    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    

    static int findIndexById(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId() == id) {
                return i;


            }
        }
        return -1;
    }

    static void printHeader() {
        System.out.println();
        System.out.printf("%-5s %-15s %-12s %-10s %10s %10s%n",
                "ID", "NAME", "DEPARTMENT", "ROLE", "SALARY", "BONUS");
        System.out.println("-------------------------------------------------------------------");
    }

    static void addEmployee() {
        if (count >= MAX) {
            System.out.println("Employee list is full!");
            return;
        }




        int id = readInt("Enter ID: ");
        if (findIndexById(id) != -1) {
            System.out.println("An employee with this ID already exists!");
            return;
        }

        String name = readString("Enter Name: ");
        String dept = readString("Enter Department: ");
        double salary = readDouble("Enter Salary: ");
        String isManager = readString("Is this a Manager? (yes/no): ");

        if (isManager.equalsIgnoreCase("yes")) {
            int team = readInt("Enter Team Size: ");
            employees[count++] = new Manager(id, name, dept, salary, team);
        } else {
            employees[count++] = new Employee(id, name, dept, salary);
        }
        System.out.println("Employee added successfully!");
    }

    static void displayAll() {
        if (count == 0) {
            System.out.println("No employees found.");
            return;
        }


        printHeader();
        for (int i = 0; i < count; i++) {
            employees[i].display();
        }
        System.out.println("\nTotal Employees: " + count);
    }

    static void searchById() {
        int id = readInt("Enter ID to search: ");
        int index = findIndexById(id);

        if (index == -1) {
            System.out.println("Employee not found.");
        } else {
            printHeader();
            employees[index].display();
        }
    }

    static void searchByName() {
        String key = readString("Enter name (or part of name): ").toLowerCase();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (employees[i].getName().toLowerCase().contains(key)) {
                if (!found) {
                    printHeader();
                    found = true;
                }
                employees[i].display();
            }
        }
        if (!found) {
            System.out.println("No employee found with that name.");
        }
    }




    static void updateSalary() {
        int id = readInt("Enter ID to update salary: ");
        int index = findIndexById(id);

        if (index == -1) {
            System.out.println("Employee not found.");
            return;
        }
        double newSalary = readDouble("Enter new salary: ");
        employees[index].setSalary(newSalary);
        System.out.println("Salary updated successfully!");
    }

    static void deleteEmployee() {
        int id = readInt("Enter ID to delete: ");
        int index = findIndexById(id);

        if (index == -1) {
            System.out.println("Employee not found.");
            return;
        }
        



        for (int i = index; i < count - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[--count] = null;
        System.out.println("Employee deleted successfully!");
    }

    static void showHighestPaid() {
        if (count == 0) {
            System.out.println("No employees found.");
            return;
        }
        Employee top = employees[0];
        for (int i = 1; i < count; i++) {
            if (employees[i].getSalary() > top.getSalary()) {
                top = employees[i];
            }
        }
        System.out.println("\nHighest Paid Employee:");
        printHeader();
        top.display();
    }
}
