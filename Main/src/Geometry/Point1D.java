/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

/**
 *
 * @author audia
 */
public class Point1D extends PointFeatures{
    private int x;
    

    public Point1D(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    @Override
    public String toString() {
        String res="Point1D:" + "x=" + x ;
        if(this.getColor()!=null)
            res+=" "+this.getColor();
        if(this.getTime()!=null)
            res+=" "+this.getTime();
        return res;
        
    }

   
    
    
}
