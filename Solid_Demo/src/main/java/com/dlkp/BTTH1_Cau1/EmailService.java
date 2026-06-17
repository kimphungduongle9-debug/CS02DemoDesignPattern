/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau1;

/**
 *
 * @author admin
 */
public class EmailService {
    public void sendEmail(Student student){
        System.out.println("Sending email, full name: " + student.getFullName());
        System.out.print(", mssv: " + student.getMssv());
        System.out.print(", gpa: " + student.getGpa());
    }
}
