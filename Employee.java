package com.codegnan.inheritance;
class Employee {
    String name;
    double basicSalary;

    // Constructor
    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Method to print basic salary
    void calculateSalary() {
        System.out.println("Basic Salary of " + name + ": " + basicSalary);
    }
}



