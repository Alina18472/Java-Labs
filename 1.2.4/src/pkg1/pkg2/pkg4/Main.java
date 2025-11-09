/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.pkg2.pkg4;

/**
 *
 * @author audia
 */
public class Main {

    public static void main(String[] args) {
        Department dep1 = new Department("It",null);
        Employee e1= new Employee("Петров",dep1);
        Employee e2= new Employee("Козлов",dep1);
        Employee e3= new Employee("Сидоров",dep1);
       
        dep1.Boss = e2;
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(" ");
        
        dep1.Boss= e3;
        
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
    }
    
}
