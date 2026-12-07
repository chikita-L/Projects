
package com.company.employee.model.exception.service;

import com.company.employee.model.Employee;
import com.company.employee.model.exception.EmployeeNotFoundException;
import com.company.employee.model.exception.InvalidAgeException;
import com.company.employee.model.exception.InvalidSalaryException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmployeeService {

    private Map<Integer, Employee> employees = new HashMap<>();
    private Set<String> departments = new HashSet<>();

    // Add Employee
    public void addEmployee(Employee employee)
            throws InvalidAgeException, InvalidSalaryException {

        if (employee.getAge() < 18 || employee.getAge() > 100) {
            throw new InvalidAgeException("Age must be between 18 and 100.");
        }

        if (employee.getSalary() < 0) {
            throw new InvalidSalaryException("Salary cannot be negative.");
        }

        if (employees.containsKey(employee.getEmployeeId())) {
            System.out.println("Employee ID already exists.");
            return;
        }

        employees.put(employee.getEmployeeId(), employee);
        departments.add(employee.getDepartment());

        System.out.println("Employee added successfully!");
    }

    // Display All Employees
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee employee : employees.values()) {
            System.out.println(employee);
            System.out.println("--------------------");
        }
    }

    // Search Employee
    public Employee searchEmployee(int employeeId)
            throws EmployeeNotFoundException {

        Employee employee = employees.get(employeeId);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                    "Employee not found with ID: " + employeeId);
        }

        return employee;
    }

    // Delete Employee
    public void deleteEmployee(int employeeId)
            throws EmployeeNotFoundException {

        Employee employee = searchEmployee(employeeId);
        employees.remove(employeeId);

        System.out.println("Employee deleted: " + employee.getName());
    }

    // Update Employee
    public void updateEmployee(int employeeId, String name,
            String email, int age, String department,
            String designation, double salary)
            throws EmployeeNotFoundException,
                   InvalidAgeException, InvalidSalaryException {

        Employee employee = searchEmployee(employeeId);

        if (age < 18 || age > 100) {
            throw new InvalidAgeException(
                    "Age must be between 18 and 100.");
        }

        if (salary < 0) {
            throw new InvalidSalaryException(
                    "Salary cannot be negative.");
        }

        employee.setName(name);
        employee.setEmail(email);
        employee.setAge(age);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setSalary(salary);

        departments.add(department);

        System.out.println("Employee updated successfully!");
    }

    // Display Employees By Department
    public void employeesByDepartment(String department) {
        boolean found = false;

        for (Employee employee : employees.values()) {
            if (employee.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(employee);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees in this department.");
        }
    }

    // Display Employees By Designation
    public void employeesByDesignation(String designation) {
        boolean found = false;

        for (Employee employee : employees.values()) {
            if (employee.getDesignation().equalsIgnoreCase(designation)) {
                System.out.println(employee);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees with this designation.");
        }
    }

    // Sort Employees
    public void sortEmployees(Comparator<Employee> comparator) {
        List<Employee> list = new ArrayList<>(employees.values());
        list.sort(comparator);

        for (Employee employee : list) {
            System.out.println(employee);
            System.out.println("--------------------");
        }
    }

    // Employee Statistics
    public void employeeStatistics() {
        double totalSalary = 0;

        for (Employee employee : employees.values()) {
            totalSalary += employee.getSalary();
        }

        System.out.println("Total Employees: " + employees.size());
        System.out.println("Total Departments: " + departments.size());
        System.out.println("Total Salary: " + totalSalary);

        if (!employees.isEmpty()) {
            System.out.println(
                    "Average Salary: " + totalSalary / employees.size());
        }
    }

    // Department Management
    public void displayDepartments() {
        if (departments.isEmpty()) {
            System.out.println("No departments available.");
            return;
        }

        for (String department : departments) {
            System.out.println(department);
        }
    }

    // Iterator Example
    public void displayEmployeesUsingIterator() {
        Iterator<Employee> iterator = employees.values().iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
            System.out.println("--------------------");
        }
    }
}
