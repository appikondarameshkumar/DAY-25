package com.codegnan.inheritance;
//Main class
public class Main {
 public static void main(String[] args) {
     // Create Employee object
     Employee emp = new Employee("Alice", 30000);
     emp.calculateSalary();

     // Create Manager object
     Manager mgr = new Manager("Bob", 50000);
     mgr.calculateSalary();                 // Only basic salary
     mgr.calculateSalary(10000);            // Basic + bonus
     mgr.calculateSalary(10000, 5000);      // Basic + bonus + allowance
 }
}
