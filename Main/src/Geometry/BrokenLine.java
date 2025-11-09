/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author audia
 */
public class BrokenLine {
   
    public List<Point> points;
    public BrokenLine(Point... points) {
        this.points = new ArrayList<>();
        for (Point point : points) {
            this.points.add(point);
        }
    }
    public double brokenLineLength() {
        double len = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            double x = points.get(i).getX() - points.get(i + 1).getX();
            double y = points.get(i).getY() - points.get(i + 1).getY();
            len += Math.sqrt(x*x + y*y);
        }
        return len;
    }
    public void addPoints(Point... points2) {
        for (Point point : points2) {
            points.add(point);
        }
    }

    @Override
    public String toString() {
        if (points.size()>0)
        return "BrokenLine[" + points + ']';
        else
            return "BrokenLine[]";
    }
 
}
