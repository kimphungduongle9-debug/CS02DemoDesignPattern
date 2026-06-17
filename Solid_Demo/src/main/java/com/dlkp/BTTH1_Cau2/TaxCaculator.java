/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau2;

/**
 *
 * @author admin
 */
public class TaxCaculator {
    private double rate;

    public TaxCaculator(double rate) {
        this.rate = rate;
    }

    /**
     * @return the rate
     */
    public double getRate() {
        return rate;
    }

    /**
     * @param rate the rate to set
     */
    public void setRate(double rate) {
        this.rate = rate;
    }
    public double calculateTax(double amount){
        return amount * rate;
    }
    
}
