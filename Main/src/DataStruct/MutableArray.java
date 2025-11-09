/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

import java.util.Arrays;
import java.util.List;


public class MutableArray {
    private  int [] values;
    private int len=0;

    public MutableArray() {
        this.values = new int[0];
    }

    public MutableArray(int...values) {
        this.values = values;
        len=values.length;
    }
     public MutableArray(List<Integer> values2) {
        this.values = new int[values2.size()];
        for (int i=0;i<values2.size();i++)
            this.values[i]=values2.get(i);
        this.len = values2.size();
   
    }
     public void addNewValue(int newValue){
        int[] newValues = new int[len + 1];
        for (int i = 0; i < len; i++) {
            newValues[i] = values[i];
        }
        newValues[len] = newValue;
        values = newValues;
        len++;
         
    }
    public void addNewValue(int newValue,int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        len++;
        int[] newValues = new int[len];
        for (int i=0; i<position;i++) 
            newValues[i]=values[i];
        
        newValues[position] = newValue;
        
        for (int i=position+1; i<len;i++) 
            newValues[i]=values[i-1];
        
        values = newValues;
     
    }
     public void addSetOfValues(int [] newSet,int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        
        len+=newSet.length;
        int len2= newSet.length,index=0,k=0;
        
        int[] newValues = new int[len];
        
        for (int i=0; i<position;i++) {
            newValues[i]=values[k];
            k++;
        }
        for (int i=position; i<len2+position;i++){
            newValues[i]=newSet[index];
            index++;     
        }
        for (int i=len2+position; i<len;i++){
            newValues[i]=values[k];
                
        }
        values=newValues;
    } 
    
    public void addSetOfValues(int [] newSet){
        int len1=len;
        len+=newSet.length;
        int len2= newSet.length,index=0;
        
        int[] newValues = new int[len];
        for (int i=0; i<len1;i++) 
            newValues[i]=values[i];
            
        for (int i=len1; i<len;i++){ 
            newValues[i]=newSet[index];
            index++;
        }
            
        values = newValues;
    }
     
    public void addSetOfValues(List<Integer> newSet,int position){
         if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        
        len+=newSet.size();
        int len2= newSet.size(),index=0,k=0;
        
        int[] newValues = new int[len];
        
        for (int i=0; i<position;i++) {
            newValues[i]=values[k];
            k++;
        }
        for (int i=position; i<len2+position;i++){
            newValues[i]=newSet.get(index);
            index++;     
        }
        for (int i=len2+position; i<len;i++){
            newValues[i]=values[k];
                
        }
        values=newValues;
    }
    
    public void addSetOfValues(List<Integer> newSet){
        int len1=len;
        len+=newSet.size();
        int len2= newSet.size(),index=0;
        
        int[] newValues = new int[len];
        for (int i=0; i<len1;i++) 
            newValues[i]=values[i];
            
        for (int i=len1; i<len;i++){
            newValues[i]=newSet.get(index);
            index++;
        }
            
        values = newValues;
    }
    public void removeValue(int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        len--;
        int[] newValues = new int[len];
        for (int i=0; i<position;i++) 
            newValues[i]=values[i];
        for(int i=position;i<len;i++){
            newValues[i]=values[i+1];
        }
        values=newValues;
       
    }
    public int returnValue(int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        return values[position];
    }
    public void replaceValue(int position, int newValue){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        values[position]=newValue;
    }
    public boolean isArrayEmpty(){
        if(len==0)
            return true;
        else
            return false;
    }
    
    public int arrayLength(){
        return len;
    }
    public int[] getValues() {
        return  Arrays.copyOf(values, values.length);
    }
    @Override
    public String toString() {
        return Arrays.toString(values);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
