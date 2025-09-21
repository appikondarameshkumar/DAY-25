package com.codegnan.inheritance;
//Subclass Manager
class Manager extends Employee {

 // Constructor
 Manager(String name, double basicSalary) {
     super(name, basicSalary);
 }

 // Overloaded method: basic + bonus
 void calculateSalary(double bonus) {
     System.out.println("Salary of " + name + ": " + (basicSalary + bonus));
 }

 // Overloaded method: basic + bonus + allowance
 void calculateSalary(double bonus, double allowance) {
     System.out.println("Salary of " + name + ": " + (basicSalary + bonus + allowance));
 }
}
