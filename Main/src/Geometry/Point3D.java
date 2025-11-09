/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

/**
 *
 * @author audia
 */
public class Point3D extends PointFeatures{
    private int x;
    private int y;
    private int z;
    

    public Point3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    @Override
    public String toString() {
         String res="Point3D:" + "x=" + x + ", y=" + y + ", z=" + z ;
        if(this.getColor()!=null)
            res+=" "+this.getColor();
        if(this.getTime()!=null)
            res+=" "+this.getTime();
        return res;
     
    }

    
    
}
