/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package start;

/**
 *
 * @author audia
 */
public class InOne {
    public static String [] unite(String[] arr, String[] arr2){
        int k = 0;
        String [] NewArr= new String[arr.length+arr2.length];
        for(int i=0;i<arr.length;i++){
            NewArr[i]=arr[i];
            k++;
        }
        for(int i=0;i<arr2.length;i++){
            NewArr[i+k]=arr2[i];
            
        }
        return NewArr;
    }
}
