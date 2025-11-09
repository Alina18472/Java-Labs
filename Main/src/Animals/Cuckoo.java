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
public class Cuckoo extends Bird {

    @Override
    public void song() {
       Random random = new Random();
       int randomNumber = random.nextInt(10) + 1;
       for(int i=0;i<randomNumber;i++)
           System.out.println("ку-ку ");
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
