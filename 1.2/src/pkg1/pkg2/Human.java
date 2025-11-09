/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg1.pkg2;


public class Human {
    String name;
    int height;
    public Human (String name){
        this.name = name;
    }
    public Human(String name, int height){
        this.name = name;
        this. height =height;
    }
    
    public String toString(){
        return name+ ", " +"рост: "+ height;
    }
}
