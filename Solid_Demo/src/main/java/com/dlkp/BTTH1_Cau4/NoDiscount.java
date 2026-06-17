/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau4;

/**
 *
 * @author admin
 */
public class NoDiscount implements DiscountPolicy{
    public double apply(double price){
        return price;
    }
}
