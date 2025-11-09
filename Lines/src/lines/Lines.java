/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lines;

/**
 *
 * @author audia
 */
public class Lines {

    public static void main(String[] args) {
        Point p1 = new Point(1,3);
        Point p2 = new Point(23,8);
        Line l1 = new Line(p1,p2);
        
        Point p3 = new Point(5,10);
        Point p4 = new Point(25,10);
        Line l2 = new Line(p3,p4);
        
        Line l3 = new Line(p1,p4);
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        
        p1.x = 13;
        p4.x = 67;
        p3.y = 10000;
        System.out.println(l3);
        
    }
    
}
