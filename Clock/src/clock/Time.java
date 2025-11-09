/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clock;

/**
 *
 * @author audia
 */
public class Time {
    int sec;
    int h;
    int min;
    public Time(int sec){
        this.sec =sec;
    }
    public String toString(){
        h = sec/3600;
        min = (sec%3600)/60;
        sec = sec%60;
        if (h>=24) h=h/24;
        
        return " "+ h + ":" + min + ":" + sec;
    }
}
