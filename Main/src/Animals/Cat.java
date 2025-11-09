/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animals;

/**
 *
 * @author audia
 */
public class Cat {
    String name;

    public Cat(String name) {
        this.name = name;
    }
    public void meow(){
        System.out.println(name + ": ìÿó!");
    }
    public void meow(int n){
        String res=name+": ";
        while(n!=1){
            res+="ìÿó-";
            n--;
        }
        if (n==1){
            res+="ìÿó!";
            n--;
        }
        System.out.println(res);
    }
    @Override
    public String toString() {
        return "Cat{" + "name=" + name + '}';
    }
    
}
