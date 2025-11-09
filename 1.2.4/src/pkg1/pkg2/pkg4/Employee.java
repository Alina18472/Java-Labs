/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg1.pkg2.pkg4;

/**
 *
 * @author audia
 */
public class Employee {
    String HumanName;
    Department d;
    
    public Employee(String HumanName, Department d){
        this.HumanName = HumanName;
        this.d = d;
    }
    public String toString(){
        if(this == d.Boss)
            return " "+ HumanName + " начальник отдела "+d.DepName;
        else
            return " "+ HumanName + " работает в отделе "+ d.DepName + ", начальник которого "+d.Boss.HumanName;
    }
}
