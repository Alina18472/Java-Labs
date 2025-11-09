/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Weapon;

/**
 *
 * @author audia
 */
public abstract class Weapon {
    int ammo;
    public Weapon(int ammo){
        if(ammo<0) throw new RuntimeException();
        this.ammo = ammo;
    }
    abstract void shoot();
    
    public int ammo(){
        return ammo;
    }
    public boolean getAmmo(){
        if(ammo==0)
            return false;
        ammo--;
        return false;
    }
    public int load(int ammo){
        if(ammo<0) throw new RuntimeException();
        int tmp = ammo;
        this.ammo = ammo;
        return tmp;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}

