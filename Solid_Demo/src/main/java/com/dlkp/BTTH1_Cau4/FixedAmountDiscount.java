/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau4;

/**
 *
 * @author admin
 */
public class FixedAmountDiscount implements DiscountPolicy{
    private double fixedAmount;

    @Override
    public double apply(double price) {
        double result = price - getFixedAmount();
        return result <0 ? 0 : result;
    }

    /**
     * @return the fixedAmount
     */
    public double getFixedAmount() {
        return fixedAmount;
    }

    /**
     * @param fixedAmount the fixedAmount to set
     */
    public void setFixedAmount(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }
    
    
}
