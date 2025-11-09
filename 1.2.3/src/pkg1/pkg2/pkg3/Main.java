/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.pkg2.pkg3;

public class Main {

   
    public static void main(String[] args) {
        Name n1 = new Name("Борис");
        Name n2 = new Name("Чудов","Петр");
        Name n3 = new Name("Чудов","Иван");
        
        Human GrandFather = new Human(n3);
        Human father = new Human(n2,GrandFather);
        Human son = new Human(n1,father);
        
        System.out.println(son);
        System.out.println(father);
        System.out.println(GrandFather);
    }
    
}
