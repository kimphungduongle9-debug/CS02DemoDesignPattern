/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau1;

/**
 *
 * @author admin
 */
public class OldStudent {
    private String mssv;
    private String fullName;
    private double gpa;

    public OldStudent(String mssv, String fullName, double gpa) {
        this.mssv = mssv;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    /**
     * @return the mssv
     */
    public String getMssv() {
        return mssv;
    }

    /**
     * @param mssv the mssv to set
     */
    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    /**
     * @return the fullName
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * @param fullName the fullName to set
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * @return the gpa
     */
    public double getGpa() {
        return gpa;
    }

    /**
     * @param gpa the gpa to set
     */
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void saveFile(){
        System.out.println("Saving student, full name: " + this.fullName);
        System.out.print(", mssv: " + this.mssv);
        System.out.print(", gpa: " + this.gpa);
    }
    public void sendEmail(){
        System.out.println("Sending email, full name: " + this.fullName);
        System.out.print(", mssv: " + this.mssv);
        System.out.print(", gpa: " + this.gpa);
    }
}
