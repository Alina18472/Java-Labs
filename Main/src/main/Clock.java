/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class Clock {
    private int sec;
   
    public Clock(int sec){
        setSec(sec);
            
    }
    public Clock(int h, int min, int sec) {
        
        this(sec+min*60+h*60*60);
       
    }
    
    
    public int getSec() {
        return sec;
    }

    public final void setSec(int sec) {
        if(sec<0)
            throw new IllegalArgumentException("sec is not positive");
        else
            this.sec =sec%(24*60*60);
        
    }
    
    
    public int hours(){
        int h;
        h=sec/3600;
        
        return h;
    }
    public int minutes(){
        int min;   
        min = (sec%3600)/60;
        return min;
    }
    public int seconds(){
        sec = sec%60;
        return sec;
    }
    public String toString(){
        int h;
        int min;
        h = sec/3600;
        min = (sec%3600)/60;
        sec = sec%60;
        
        
        return " "+ h + ":" + min + ":" + sec;
    }
}
