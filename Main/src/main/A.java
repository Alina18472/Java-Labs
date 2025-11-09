/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
public class A {
    String txt;

    public A(String txt) {
        this.txt = txt;
    }
    
     void test(){
        System.out.println("  fdfd");
    }
}
//конструкторы не наследуются!! Но мы обязаны в своем классе вызвать 
//какой-нибудь из конструкторов класса родителя
//конструкторы поменять нельзя, надо к ним обращаться
//поля можно дополнить, изменить нельзя,если указать то же имя, то будет затемнение
//у методов можно поменять поведение или перегрузить
//
//некоторые классы могут быть абстрактными, это класс, который не завершен
//у абстрактного метода нет тела
//Полиморфизм не может существовать на полях,
//существует только на методах(не статических)

//class B extends A{
//    String txt1;
//
//    public B(String txt) {
//        super(txt);
//    }
//
//    public void test(){
//        super.test();
//        System.out.println(((A)this).txt);
//    }
//}