/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

/**
 *
 * @author audia
 */
public class Circle extends Shape {
   private Point center;
    private int radius;
    
    public Circle(int x,int y,int radius){
        this(new Point(x,y),radius);
    }
    public Circle(Point center, int radius) {
        setCenter(center);
        setRadius(radius);
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    public Point getCenter() {
        return new Point(center.getX(),center.getY());
    }

    public void setCenter(Point center) {
        this.center = new Point(center.getX(),center.getY());
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if(radius<=0)
            throw new IllegalArgumentException( "radius is not positive");
        else
            this.radius = radius;
    }

    
    
    
    @Override
    public String toString() {
        return "Circle{" + "center=" + center + ", radius=" + radius + '}';
    }
    
}
