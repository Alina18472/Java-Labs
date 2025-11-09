/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometry;

/**
 *
 * @author audia
 */
public class Line {
    private Point start,end;
    
    
    public Line(Point start, Point end){
        setStart(start);
        setEnd(end);
    }
    public Line(int x1,int y1, int x2,int y2){
        this(new Point(x1,y1),new Point(x2,y2));
    }
    
    public int lineLength(){
        int res;
        double x,y;
        x=end.getX()-start.getX();
        y=end.getY()-start.getY();
        res=(int)Math.sqrt(x * x + y * y);
        return res;
        
    }

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }

    public void setStart(Point start) {
        this.start = new Point(start.getX(),start.getY());
    }

    public void setEnd(Point end) {
        this.end = new Point(end.getX(),end.getY());
    }
    
    public String toString(){
        return "Line(" + "Start = " +start +";" +"End = " +end +")";
    }
}
