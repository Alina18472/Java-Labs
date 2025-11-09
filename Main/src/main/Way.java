/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class Way {
    
     final City city;
    private int cost;

    public Way(City city, int cost) {
        this.city= city;
        setCost(cost);
    }

    
    
    public City getCity() {
        return city;
    }
    
    
    public int getCost() {
        return cost;
    }
    
    public void setCost(int cost) {
        this.cost = cost;
    }

   
    
    @Override
    public String toString() {
        return " "+city.getName() + ": " + cost;
    }
    
    

}
