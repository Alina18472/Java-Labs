/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Weapon;

import Weapon.Gun;

/**
 *
 * @author audia
 */
public class MachineGun extends Gun{
 
    final int rapidity;

    public MachineGun() {
        this(30,30);
    }
    public MachineGun(int maxAmm) {
            this(maxAmm,maxAmm/2);
           
        }

    public MachineGun(int rapidity, int maxAmm) {
        super(maxAmm);
        if(rapidity<=0)
            throw new IllegalArgumentException("argument must be positive");
        this.rapidity = rapidity;
    }

  
    
    @Override
    
    public void shoot(){
        for(int i=0;i<rapidity;i++)
            super.shoot();
    }
    public void shoot(int N){
        for(int i=0;i<rapidity*N;i++)
            super.shoot();
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
