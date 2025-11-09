/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

import Geometry.Point;
import Geometry.BrokenLine;

public class Square{
    private Point topLeftAngle;
    private int sideLength;
    

    public Square(int x1,int y1,int sideLength) {
        this(new Point(x1,y1),sideLength);
    }
    
    public Square(Point topLeftAngle, int sideLength) {
        this.topLeftAngle = topLeftAngle;
        setSideLength(sideLength);
            
    }
   
    public int getSideLength() {
        return sideLength;
    }

    public void setSideLength(int sideLength) {
        if(sideLength<=0)
            throw new IllegalArgumentException( "sideLength is not positive");
        else
            this.sideLength = sideLength;
    }

    public Point getTopLeftAngle() {
        return new Point(topLeftAngle.getX(),topLeftAngle.getY());
    }

    public void setTopLeftAngle(Point topLeftAngle) {
        this.topLeftAngle = new Point(topLeftAngle.getX(),topLeftAngle.getY());
    }
    
    public BrokenLine BrokenLine(){
        BrokenLine line1 = new BrokenLine();
        
        Point topRightAngle= new Point(topLeftAngle.getX()+sideLength,topLeftAngle.getY());
        Point bottomLeftAngle = new Point(topLeftAngle.getX(),topLeftAngle.getY()-sideLength);
        Point bottomRightAngle = new Point(topLeftAngle.getX()+sideLength,topLeftAngle.getY()-sideLength);
        
        line1.addPoints(topLeftAngle);
        line1.addPoints(topRightAngle);
        line1.addPoints(bottomRightAngle);
        line1.addPoints(bottomLeftAngle);
        return line1;
    }
    @Override
    public String toString() {
        return " вадрат в точке "+topLeftAngle+ " со стороной "+sideLength;
    }
    
    
}


































