/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau4;

/**
 *
 * @author admin
 */
public class Solid_Demo {
    public static void main(String[] args) {
        NoDiscount noDiscount = new NoDiscount();
        System.out.println("Amount: " + noDiscount.apply(800000));
        
        PercentageDiscount percentageDiscount = new PercentageDiscount();
        percentageDiscount.setRate(0.3);
        System.out.println("Amount: " + percentageDiscount.apply(800000));
        
        FixedAmountDiscount amountDiscount = new FixedAmountDiscount();
        amountDiscount.setFixedAmount(500000);
        System.out.println("Amount: " + amountDiscount.apply(800000));
        
    }
}
