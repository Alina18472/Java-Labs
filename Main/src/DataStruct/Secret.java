/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 *
 * @author audia
 */
public class Secret {
    private String name; 
    private String secretText; 
    int count=0;
    private List<Secret> secrets = new ArrayList<>();
    
  

    public Secret(String name,String secretText) {
        this.name = name;
        this.secretText = secretText;
       
    }
    public Secret(Secret secret, String name){   
        
        this.name = name;
       
        this.secrets = secret.secrets;
        
        this.secretText = newSecretText(secret);
        this.count = secret.inWichTurn();
        
        System.out.println(secret.name+ " сказал, что "+ secret.secretText);  
    }

    public String newSecretText(Secret secret){
        int  N = (int)(secret.secretText.length()*0.1);
        Random random = new Random();
        int x = random.nextInt(N + 1);
        String newText = secret.addNewInfoToTheSecret(secret,x);
        return newText;
    }
  
    
    public String addNewInfoToTheSecret(Secret secret2,int x){
        if(!secrets.contains(secret2)){
                secrets.add(secret2);       
        }
        else throw new IllegalArgumentException("WROOONG");
        
        int secretTextLength = secret2.getSecretText().length();
        Random random = new Random();
        String newSecretText = secret2.getSecretText();
        for (int i = 0; i < x; i++){
            int randomIndex = random.nextInt(secretTextLength); // Генерируем случайный индекс
            char randomChar = (char) (random.nextInt(26) + 'А'); // Генерируем случайный символ от 'a' до 'z'   
            newSecretText = newSecretText.substring(0, randomIndex) + randomChar + newSecretText.substring(randomIndex);   
        }
        
        return newSecretText;
    }
   

//
//    public String getNameOfPerson(int n) {
//     
//        return secrets.get(n).getName();
//}

    public List<Secret> getSecrets() {
        return secrets;
    }
    
  
    public int inWichTurn(){
        int res = count+1;
        return res;
    }
    public int howManyMoreKnows(){
        int res = count+1;
        return res-1;
    }
    public String getSecretText() {
        return secretText;
    }

    public String getName() {
        return name;
    }

    public void setSecretText(String secretText) {
        this.secretText = secretText;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        
        return  name +": это секрет!" ;
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}

















































































// public String getNameOfPerson(int n) {
//    if (n == 0) {
//        return name;
//    } else if (n > 0 && n <= secrets.size()) {
//        return secrets.get(n-1).getName();
//    } else if (n < 0 && Math.abs(n) <= secrets.size()) {
//        return secrets.get(secrets.size() + n).getName();
//    } else {
//        throw new IllegalArgumentException("Invalid index");
//    }
//}
//    public int getDifferenceInTextLength(int n) {
//    if (n == 0) {
//        return 0;
//    } else if (n > 0 && n <= secrets.size()) {
//        return secretText.length() - secrets.get(n-1).getSecretText().length();
//    } else if (n < 0 && Math.abs(n) <= secrets.size()) {
//        return secretText.length() - secrets.get(secrets.size() + n).getSecretText().length();
//    } else {
//        throw new IllegalArgumentException("Invalid index");
//    }