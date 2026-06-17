/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau3;

/**
 *
 * @author admin
 */
public class SalaryCalc {
    private double baseSalary = 8000000;

    public SalaryCalc() {
    }
    
    public double calSalary(String type) throws IllegalAccessException{
        if("FULL_TIME".equals(type)){
            return this.baseSalary;
        }
        else if("PART_TIME".equals(type)){
            return this.baseSalary * 0.5;
        }
        else if("INTERN".equals(type)){
            return this.baseSalary *0.3;
        }
        else{
            throw new IllegalAccessException("Not support type" + type);
        }
    }
}
