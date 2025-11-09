/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package houses;

/**
 *
 * @author audia
 */
public class Home {
    int N;
    public Home(int N){
        this.N = N;
    }
    public String toString(){
        if (N%10==1)
           return "дом с "+ N +" этажом";
        else
            return "дом с "+ N +" этажами";
    }
}
