/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanwithaname;

/**
 *
 * @author audia
 */
public class Name {
    String x1;
    String x2;
    String x3;
    
    public Name(String x1){
        this.x1 = x1;
        
    }
    public Name(String x1, String x2){
        this.x1 = x1;
        this.x2 = x2;
        
    }
    
    public Name(String x1,String x2,String x3){
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
        
    }
    public String toString(){
        if (x3==null && x2!=null)
           return " "+x1 +" " +x2;
        if (x3==null && x2==null)
           return " "+x1;
        else
            return " "+ x1+" " +x2+ " " +x3;
    }
}
