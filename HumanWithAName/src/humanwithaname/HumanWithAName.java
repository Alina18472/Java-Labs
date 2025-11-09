/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package humanwithaname;

/**
 *
 * @author audia
 */
public class HumanWithAName {

   
    public static void main(String[] args) {
        Name n1 = new Name("Клеопатра");
        Name n2 = new Name("Пушкин","Александр","Сергеевич");
        Name n3 = new Name("Маяковский", "Владимир");
        Human person1 = new Human(n1,152);
        Human person2 = new Human(n2,167);
        Human person3 = new Human(n3,189);
        System.out.println(person1);
        System.out.println(person2);
        System.out.println(person3);
    }
    
   


    
}

