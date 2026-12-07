
package com.company.employee.model;

public class Employee {

    private int employeeId;
    private String name;
    private String email;
    private int age;
    private String department;
    private String designation;
    private double salary;

    // Constructor
    public Employee(int employeeId, String name, String email,
                    int age, String department,
                    String designation, double salary) {

        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    // Getters and Setters
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString method
    @Override
    public String toString() {
        return "Employee ID: " + employeeId
                + "\nName: " + name
                + "\nEmail: " + email
                + "\nAge: " + age
                + "\nDepartment: " + department
                + "\nDesignation: " + designation
                + "\nSalary: " + salary;
    }
}
