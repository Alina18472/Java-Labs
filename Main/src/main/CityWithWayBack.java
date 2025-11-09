/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class CityWithWayBack extends City{

    public CityWithWayBack(String name) {
        super(name);
    }
     @Override
    public void addNewWay(Way way) {
        
        for (Way x : this.getWays()){ 
            if (x.getCity() == way.getCity()){
                return;
            }
        }
        super.addNewWay(way);
        Way wayBack = new Way(this, way.getCost());
        
        way.getCity().addNewWay(wayBack);
    }
    
}
