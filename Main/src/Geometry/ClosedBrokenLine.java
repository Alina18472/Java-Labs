/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

/**
 *
 * @author audia
 */
public class ClosedBrokenLine extends BrokenLine {

    public ClosedBrokenLine(Point... points) {
        super(points);
        
    }
     public double brokenLineLength() {
        double len = super.brokenLineLength();
        
        double x = points.get(points.size() - 1).getX() - points.get(0).getX();
        double y = points.get(points.size() - 1).getY() - points.get(0).getY();
        len += Math.sqrt(x*x + y*y);
        return len;
    }
}
    

