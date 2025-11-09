/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class Name {
    
    private final String lastName;
    private final String name;
    private final String fatherName;

    public Name(String name,String lastName, String fatherName) {
        if(name==null&&lastName==null&&fatherName==null) 
            throw new IllegalArgumentException("at least one argument must not be null");
        else{
            this.name=name;
            this.lastName= lastName;
            this.fatherName= fatherName;
        }
        
    }

    public Name(String name) {
        this(name,null,null);
    }
    public Name(String name,String lastName) {
        this(name,lastName,null);
    }

    public String getLastName() {
        return lastName;
    }

    public String getName() {
        return name;
    }

    public String getFatherName() {
        return fatherName;
    }
    
    
  
    public String toString(){
        String res ="";
        if(name!=null)
            res+=name+" ";
        if(lastName!=null)
            res+=lastName+" ";
        
        if (fatherName!=null)
            res+=fatherName;
        return res;
    }
}
