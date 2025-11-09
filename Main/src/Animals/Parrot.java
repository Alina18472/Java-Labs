/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animals;

import Animals.Bird;
import java.util.Random;

/**
 *
 * @author audia
 */
public class Parrot extends Bird{
    private String text;

    public Parrot(String text) {
        this.text = text;
    }
    
    @Override
    public void song() {
        int len = text.length();
        Random random= new Random();
        int randomN =random.nextInt(len)+1;
        
        System.out.println(text.substring(0, randomN));
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
