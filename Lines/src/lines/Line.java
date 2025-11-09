/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lines;

/**
 *
 * @author audia
 */
public class Line {
    Point start,end;
    public Line(Point start, Point end){
        this.start = start;
        this.end = end;
    }
    public String toString(){
        return "Line(" + "Start = " +start +";" +"End = " +end +")";
    }
}
