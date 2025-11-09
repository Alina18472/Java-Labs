/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class House {
    private int n;
    
    public House(int n){
        setN(n);
         
    }

    public int getN() {
        return n;
    }
    public final void setN(int n) {
        if(n<0)
            throw new IllegalArgumentException("n is not positive");
        else
            this.n = n;
    }
    public String toString(){
        if (n%10==1)
           return "дом с "+ n +" этажом";
        else
            return "дом с "+ n +" этажами";
    }

}
