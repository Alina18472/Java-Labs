/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

import Geometry.Shape;
import Geometry.Point;
import Geometry.ClosedBrokenLine;

/**
 *
 * @author audia
 */
public class Triangle extends Shape{
    private Point point1;
    private Point point2;
    private Point point3;
    
    public Triangle(Point point1, Point point2, Point point3) {
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
    }
    
    @Override
    public double calculateArea() {
        //S=0.5 * |(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2))|
        
        return 0.5 * Math.abs((point1.getX() * (point2.getY() - point3.getY()) + 
        point2.getX() * (point3.getY() - point1.getY()) +
        point3.getX() * (point1.getY() - point2.getY())));
    }

     public ClosedBrokenLine getBrokenLine(){
        ClosedBrokenLine line1 = new ClosedBrokenLine();
        
        line1.addPoints(point1);
        line1.addPoints(point2);
        line1.addPoints(point3);
        
        return line1;
    }
 
    public Point getPoint1() {
        return new Point(point1.getX(),point1.getY());
    }

    public void setPoint1(Point point1) {
        this.point1 = new Point(point1.getX(),point1.getY());
    }

    public Point getPoint2() {
        return new Point(point2.getX(),point2.getY());
    }

    public void setPoint2(Point point2) {
        this.point2 = new Point(point2.getX(),point2.getY());
    }

    public Point getPoint3() {
        return new Point(point3.getX(),point3.getY());
    }

    public void setPoint3(Point point3) {
        this.point3 = new Point(point3.getX(),point3.getY());
    }

    @Override
    public String toString() {
        return "Triangle{" + "point1=" + point1 + ", point2=" + point2 + ", point3=" + point3 + '}';
    }
    
    
}
