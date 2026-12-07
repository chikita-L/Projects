
package com.company.employee.model.exception.service.comparator.main;

import java.util.Scanner;

import com.company.employee.model.Employee;
import com.company.employee.model.exception.service.EmployeeService;
import com.company.employee.model.exception.EmployeeNotFoundException;
import com.company.employee.model.exception.InvalidAgeException;
import com.company.employee.model.exception.InvalidSalaryException;
import com.company.employee.model.exception.service.comparator.NameComparator;
import com.company.employee.model.exception.service.comparator.SalaryComparator;
import com.company.employee.model.exception.service.comparator.AgeComparator;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Employees By Department");
            System.out.println("7. Employees By Designation");
            System.out.println("8. Sort Employees");
            System.out.println("9. Employee Statistics");
            System.out.println("10. Department Management");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        Employee employee = new Employee(
                                id, name, email, age,
                                department, designation, salary);

                        service.addEmployee(employee);
                        break;

                    case 2:
                        service.displayAllEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to search: ");
                        int searchId = sc.nextInt();
                        sc.nextLine();

                        System.out.println(
                                service.searchEmployee(searchId));
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String newDepartment = sc.nextLine();

                        System.out.print("Enter New Designation: ");
                        String newDesignation = sc.nextLine();

                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();
                        sc.nextLine();

                        service.updateEmployee(
                                updateId, newName, newEmail, newAge,
                                newDepartment, newDesignation, newSalary);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();

                        service.deleteEmployee(deleteId);
                        break;

                    case 6:
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        service.employeesByDepartment(dept);
                        break;

                    case 7:
                        System.out.print("Enter Designation: ");
                        String desig = sc.nextLine();

                        service.employeesByDesignation(desig);
                        break;

                    case 8:
                        System.out.println("1. Sort by Name");
                        System.out.println("2. Sort by Salary");
                        System.out.println("3. Sort by Age");
                        System.out.print("Choose sorting option: ");

                        int sortChoice = sc.nextInt();
                        sc.nextLine();

                        switch (sortChoice) {
                            case 1:
                                service.sortEmployees(new NameComparator());
                                break;
                            case 2:
                                service.sortEmployees(new SalaryComparator());
                                break;
                            case 3:
                                service.sortEmployees(new AgeComparator());
                                break;
                            default:
                                System.out.println("Invalid sorting choice.");
                        }
                        break;

                    case 9:
                        service.employeeStatistics();
                        break;

                    case 10:
                        service.displayDepartments();
                        break;

                    case 11:
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (EmployeeNotFoundException
                     | InvalidAgeException
                     | InvalidSalaryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 11);

        sc.close();
    }
}
