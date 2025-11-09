/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package start;
import java.util.Scanner;
/**
 *
 * @author audia
 */
public class Main {

    public static void main(String[] args) {
        
//создает новый объект Scanner, который будет использоваться для чтения данных с клавиатуры.
        Scanner scanner = new Scanner(System.in);
// читаем целочисленное значение, введенное с клавиатуры. Это  размер массива
        int size = scanner.nextInt();
        
//вызываем метод `nextLine()` объекта Scanner, чтобы считать символ новой строки (Enter),
//который был введен после ввода размера массива. Это необходимо, потому что
//метод `nextInt()` не считывает символ новой строки, и его нужно пропустить перед вводом элементов массива. 
        
        scanner.nextLine(); 
        
        
        String[] args2 = new String[size];// создаем массив номер 2
        
        for (int i = 0; i < size; i++) 
            args2[i] = scanner.nextLine();// заполняем массив с клавиатуры
        
        
        
        args = InOne.unite(args, args2);
        for(int i=0;i<args.length;i++){
            System.out.println(args[i]);
        }
    }

}