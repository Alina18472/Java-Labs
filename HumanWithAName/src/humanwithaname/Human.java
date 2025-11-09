/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanwithaname;

/**
 *
 * @author audia
 */
public class Human {
    Name name;
int height;
public Human (Name name){
this.name = name;
}
public Human(Name name, int height){
this.name = name;
this. height =height;
}

public String toString(){
return name+ ", " +"рост: "+ height;
}
}
