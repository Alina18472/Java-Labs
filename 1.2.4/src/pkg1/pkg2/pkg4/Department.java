/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg1.pkg2.pkg4;

/**
 *
 * @author audia
 */
public class Department {
    String DepName;
    Employee Boss;
    
    public Department(String DepName,Employee Boss){
        this.DepName= DepName;
        this.Boss = Boss;
        
    }
    public String toString(){
        
        return " "+DepName+", начальник которого "+ Boss;
    }
}
