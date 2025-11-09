/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

import java.util.Arrays;
import java.util.List;

public class UniqueStrings {
    private String [] values;
    private int len=0;

    public UniqueStrings() {
        this.values=new String[0];
        
    }
    public UniqueStrings(UniqueStrings otherValues) {
        this.values = Arrays.copyOf(otherValues.values, otherValues.len);
        this.len = otherValues.len;
    }
    public void addNewValue(String str){
        
        String[] newValues = Arrays.copyOf(values, len+1);
        for(String x:values){
            if(x==str){
                System.out.println("Значение не было добавлено");
                
                return;
            }
        }
        newValues[len]=str;
        this.values=newValues;
        System.out.println("Значение было добавлено");
        len++;
        
    }
     public void addNewSetOfValues(String ...otherValues){
        
         int i=0,flag=0,flag2=0;
         String[] newValues = Arrays.copyOf(values, len+otherValues.length);
         while(i<otherValues.length){
            for(String x:values)
               if(x==otherValues[i])
                   flag=1;
            
            if(flag==0){
                newValues[len]=otherValues[i];
                flag=0;
                flag2=1;
                len++;
            }
           
            i++;
        }
        String[] newValues2 = Arrays.copyOf(newValues, len);
        values=newValues2;
        
        if (flag2==1)
            System.out.println("Было добавлено как минимум одно значение");
                 
    }
     public void addNewSetOfValues(UniqueStrings otherValues){
        int i=0,flag=0,flag2=0;
        
         String[] newValues = Arrays.copyOf(values, len+otherValues.len);
         while(i<otherValues.len){
            for(String x:values)
               if(x==otherValues.values[i])
                   flag=1;
            
            if(flag==0){
                newValues[len]=otherValues.values[i];
                flag=0;
                flag2=1;
                len++;
            }
           
            i++;
        }
        String[] newValues2 = Arrays.copyOf(newValues, len);
        values=newValues2;
        
        if (flag2==1)
            System.out.println("Было добавлено как минимум одно значение");
     }
     public void removeValue(String str){
      
         int i=0;
         String[] newValues= Arrays.copyOf(values, len-1); 
         while(values[i]!=str){
             newValues[i]=values[i];
             i++;
         }
         int index=i;
         for(int x=index;x<len-1;x++)
            newValues[x]=values[x+1];
           
         
         values=newValues;
         len--;
     }
     
    public void removeSetOfValues(String ...otherValues){
        int newlen=len;
        
        
        for (int i = 0; i < otherValues.length; i++){
            for (int j = 0; j < values.length; j++){
                if (otherValues[i]==values[j]){
                    for (int k = j; k < values.length - 1; k++){
                        values[k] = values[k + 1];
                    }
                values = Arrays.copyOf(values, values.length - 1);
                newlen--;
                break;
                }
            }
        }
    len=newlen;
    
    }
    public void removeSetOfValues(UniqueStrings otherValues){
        int newlen=len;
        for (int i = 0; i < otherValues.len; i++){
            for (int j = 0; j < values.length; j++){
                if (otherValues.values[i]==values[j]){
                    for (int k = j; k < values.length - 1; k++){
                        values[k] = values[k + 1];
                    }
                values = Arrays.copyOf(values, values.length - 1);
                newlen--;
                break;
                }
            }
        }
    len=newlen;
    
    }
    public boolean isThereAString(String str){
        int flag=0;
        for(String x:values)
            if(x==str)
                flag=1;
         
        if(flag==0)
            return false;
        else return true;
    }
    public int sizeOfSet(){
         return len;
     }
    public String[] getValues() {
        return  Arrays.copyOf(values, values.length);
    }
    @Override
    public String toString() {
        return  Arrays.toString(values);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
