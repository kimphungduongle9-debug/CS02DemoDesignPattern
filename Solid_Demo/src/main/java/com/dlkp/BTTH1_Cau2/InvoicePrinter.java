/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau2;

/**
 *
 * @author admin
 */
public class InvoicePrinter {
    public void printInvoice(Invoice invoice, double rate, double taxAmount){
        System.out.println("Ma hoa don: " + invoice.getMaHD());
        System.out.println("Tong tien: " + invoice.getTongTien());
        System.out.println("Thue(" + rate + "%)" + taxAmount);
    }
}
