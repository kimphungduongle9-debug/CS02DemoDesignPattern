/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dlkp.BTTH1_Cau5;

/**
 *
 * @author admin
 */
public class BadRect {
    protected int height;
    protected int width;

    /**
     * @return the hight
     */
    public int getHight() {
        return height;
    }

    /**
     * @param hight the hight to set
     */
    public void setHight(int hight) {
        this.height = hight;
    }

    /**
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * @param width the width to set
     */
    public void setWidth(int width) {
        this.width = width;
    }
    public int getArea(){
        return height*width;
    }
}
