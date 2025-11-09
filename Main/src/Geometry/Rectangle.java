/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

import Geometry.Point;
import Geometry.ClosedBrokenLine;

/**
 *
 * @author audia
 */
public class Rectangle extends Shape {

    private Point topLeftAngle;
    private int width;
    private int height;
    
    public Rectangle(int x1,int y1,int width) {
        this(new Point(x1,y1),width);
    }
    public Rectangle(Point topLeftAngle, int width) {
        this(topLeftAngle, width,width);
    }
    
     public Rectangle(int x1,int y1,int width, int height) {
        this(new Point(x1,y1),width,height);
    }
    public Rectangle(Point topLeftAngle, int width, int height) {
        setTopLeftAngle(topLeftAngle);
        setWidth(width);
        setHeight(height);
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
    public ClosedBrokenLine getBrokenLine(){
        ClosedBrokenLine line1 = new ClosedBrokenLine();
        
        Point topRightAngle= new Point(topLeftAngle.getX()+width,topLeftAngle.getY());
        Point bottomLeftAngle = new Point(topLeftAngle.getX(),topLeftAngle.getY()-height);
        Point bottomRightAngle = new Point(topLeftAngle.getX()+width,topLeftAngle.getY()-height);
        
        line1.addPoints(topLeftAngle);
        line1.addPoints(topRightAngle);
        line1.addPoints(bottomRightAngle);
        line1.addPoints(bottomLeftAngle);
        return line1;
    }
    
    
    
    
    public int getWidth() {
        return width;
    }

    public final void setWidth(int width) {
        if(width<=0)
            throw new IllegalArgumentException( "width is not positive");
        else
            this.width = width;
    }
    
    
    public int getHeight() {
        return height;
    }

    public final void setHeight(int height) {
        if(height<=0)
            throw new IllegalArgumentException( "height is not positive");
        else
            this.height = height;
    }
    
    
    
     public Point getTopLeftAngle() {
        return new Point(topLeftAngle.getX(),topLeftAngle.getY());
    }

    public final void setTopLeftAngle(Point topLeftAngle) {
        this.topLeftAngle = new Point(topLeftAngle.getX(),topLeftAngle.getY());
    }
    
    

    @Override
    public String toString() {
        return "Rectangle{" + "topLeftAngle=" + topLeftAngle + ", width=" + width + ", height=" + height + '}';
        
    }
    
}
