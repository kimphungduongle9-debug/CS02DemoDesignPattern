/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau1;

/**
 *
 * @author admin
 */
public class StudentRepository {
    public void saveFile(Student student){
        System.out.println("Saving student, full name: " + student.getFullName());
        System.out.print(", mssv: " + student.getMssv());
        System.out.println(", gpa: " + student.getGpa());
    }
}
