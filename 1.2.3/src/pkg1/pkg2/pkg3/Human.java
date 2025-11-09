/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg1.pkg2.pkg3;

/**
 *
 * @author audia
 */
public class Human {
    Name name;
    Human Father;
    
    String all="";

  
    public Human(Name name){
        this.name = name;
      
    }
    public Human(Name name, Human Father){
        this.name = name;
        this.Father = Father;
    }
    
    public String toString(){
        all+=name+" ";
        if (this.Father!=null){
            
            if(Father.name.x2!=null&& this.name.x2!= Father.name.x2 && this.name.x3!= Father.name.x2)
                all+=Father.name.x2+"ович ";
            if(Father.name.x1!=null&& this.name.x2!=Father.name.x1 && this.name.x3!=Father.name.x1 && this.name.x1!=Father.name.x1)
                    all=" "+Father.name.x1+all;
           
        }
        
       
        return all;
       
    }           
}


