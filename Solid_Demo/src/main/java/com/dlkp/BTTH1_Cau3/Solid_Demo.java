/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau3;

/**
 *
 * @author admin
 */
public class Solid_Demo {
    public static void main(String[] args) throws IllegalAccessException {
//        SalaryCalc salaryCalc = new SalaryCalc();
//        String type = "FULL_TIME";
//        System.out.println("Salary " + salaryCalc.calSalary(type));

        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee();
        fullTimeEmployee.setBaseSalary(8000000);
        System.out.println("Salary: " + fullTimeEmployee.calculateSalary());
        
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee();
        partTimeEmployee.setBaseSalary(8000000);
        System.out.println("Salary: " + partTimeEmployee.calculateSalary());
    }
}
