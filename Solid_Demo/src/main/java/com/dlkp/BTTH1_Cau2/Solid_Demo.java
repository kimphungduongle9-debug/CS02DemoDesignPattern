/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau2;

/**
 *
 * @author admin
 */
public class Solid_Demo {

    public static void main(String[] args) {
        Invoice invoice = new Invoice("HD001", 1000000000);
        
        TaxCaculator taxCaculator = new TaxCaculator(0.08);
        double taxAmount = taxCaculator.calculateTax(invoice.getTongTien());
        
        InvoicePrinter invoicePrinter = new InvoicePrinter();
        invoicePrinter.printInvoice(invoice, taxCaculator.getRate()*100, taxAmount);
    }
}
