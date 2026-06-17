/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau3;

/**
 *
 * @author admin
 */
public class FullTimeEmployee extends Employee{

    @Override
    double calculateSalary() {
        return this.getBaseSalary();
    }
    
}
