/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Weapon;



public class Gun extends Weapon {
    
    private final int maxAmm;
    
    public Gun() {
        this(5);
    }
    public Gun(int ammo) {
        this(ammo,ammo);
    }

    public Gun(int ammo, int maxAmm) {
        super(ammo);
        if(maxAmm<0) 
            throw new IllegalArgumentException("Argument can't be negative");
        else
            this.maxAmm = maxAmm;
        
    }
    
    @Override
    public int load(int ammo2){
//       super.load(ammo2);
        if (ammo2<0)
            throw new IllegalArgumentException("ammo can't be negative");
        else{
            int sumAmm=ammo2+ammo;
            int leftAmm=0;

            if(sumAmm>maxAmm){
                sumAmm=maxAmm;
                leftAmm=sumAmm-maxAmm;
            }
            ammo = sumAmm;
            return leftAmm;
    }
   }
   
  
    public int unload(){
        int leftAmm;
        leftAmm = super.ammo();
        ammo = 0;
        return leftAmm;
    }
    
    
  
    @Override
    public void shoot(){
        if (ammo>0){
            System.out.println("¡¿’!");
            ammo--;
            
        }
        else if(ammo<=0)
            System.out.println(" Î‡ˆ!");
            
        
    }

    public int getMaxAmm() {
        return maxAmm;
    }

    public int getAmmunition() {
        return ammo;
    }

   
    
    public boolean stateOfTheGun(){
        if(ammo==0)
            return false;
        else 
            return true;
    }

   
    
    
    

    
   
    
}