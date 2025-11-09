/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;


/**
 *
 * @author audia
 */
public class City{
    private String name;
    private List<Way> ways = new ArrayList<>();

    public City(String name){
        setName(name);

    }
    
    public void addNewWay(Way way){
        for (Way x : ways){ 
            if (x.getCity() == way.getCity()){
                x.setCost(way.getCost());
                return;
            }
        }
        
        ways.add(way);
    }
    
    public void removeWay(Way way){
        if(way!=null)
            ways.remove(way);
    }
    
    
    public List<Way> getWays() {
         return new ArrayList<>(ways);
    }
  
    
    
    public String getName() {
        return name;
    }
   
    public final void setName(String name) {
        this.name = name;
        
    }
 
@Override
    public String toString() {
        if (ways.size()>0 && this.ways!=null)
            return "{" +  name + "," + ways + '}';
        else
            return "{" +name+ '}';
    }

    











}




// 
//    public void setWay(Way...ways2) {
//        List<Way> newWays2 = new ArrayList<>(Arrays.asList(ways2));
//        for(Way x:ways)
//            for(Way y:newWays2)
//                if(x.getCity()==y.getCity())
//                    throw new IllegalArgumentException("can't be more than one straight way between city's");
//                            
//        this.ways.addAll(newWays2);
//    
//    }
//
//