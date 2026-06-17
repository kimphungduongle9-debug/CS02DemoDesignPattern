/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.dlkp.BTTH1_Cau1;

/**
 *
 * @author admin
 */
public class Solid_Demo {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Student student = new Student("001", "Nguyen Van A", 3.0);
        
        StudentRepository repository = new StudentRepository();
        repository.saveFile(student);
        
        EmailService emailService = new EmailService();
        emailService.sendEmail(student);
    }
}
