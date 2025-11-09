/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package People;

import main.Name;

/**
 *
 * @author audia
 */
public class Human {
    private String firstName;
    private Name fullName;
    private int height;
    private final Human father;
    

  
    public Human(String firstName,int height){
        this(new Name(firstName),height,null);
      
    }
    public Human(String firstName,int height, Human father){
        this(new Name(firstName),height,father);
    }
    public Human(Name fullName,int height){
        this(fullName,height,null);
    }
    public Human(Name fullName,int height, Human father){
        setHeight(height);
        this.fullName = fullName;
        this.father = father;
    }

    public String getFirstName() {
        return firstName;
    }

    public Name getFullName() {

        String lastName = fullName.getLastName();
        String fatherName = fullName.getFatherName();
        Human parent = father;
        while(lastName==null && parent!=null){
            lastName= parent.fullName.getLastName();
            parent = parent.father;
        }
        if(fatherName == null && father!=null){
            fatherName = father.fullName.getName() + "ович";
            
        }
        Name newName = new Name(fullName.getName(),lastName,fatherName);
        return newName;
    }

    public int getHeight() {
        return height;
    }

    public Human getFather() {
        return father;
//        return new Human(father.getFullName(),father.getHeight(),father.getFather());
        
    }

    public void setHeight(int height) {
        if(height<=0&&height>500)
            throw new IllegalArgumentException("height is beyond limits");
        else
            this.height = height;
    }
    
    public String toString(){
     
        return getFullName().toString()+" "+height;
    }           
}
