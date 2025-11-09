/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author audia
 */
public class FixMaximum {
    
    private final int [] values ;
    private int len=0;

    public FixMaximum() {
        this(100);
    }

    public FixMaximum(int max) {
        this.values= new int[max];
    }
     public FixMaximum(List<Integer> values2) {
        this.values = new int[values2.size()];
        for (int i=0;i<values2.size();i++)
            this.values[i]=values2.get(i);
        this.len = values2.size();
        
        
    }
    public void addNewValue(int newValue){
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        
       
        values[len]=newValue;
        len++;
         
    }
    public void addNewValue(int newValue,int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        for (int i=len; i>position;i--) 
            values[i]=values[i-1];
        values[position] = newValue;
        len++;
        
    }
    public void addSetOfValues(int [] newSet,int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        int len2= newSet.length;
        
        for (int i=len+len2; i>len2;i--) //3+3=6
                values[i]=values[i-len2];
        for (int i=position+len2-1; i>=position;i--){//2>=1
            values[i]=newSet[len2-1];
            
            len2--;
                
        }
       
        len += newSet.length;

    } 
    
    public void addSetOfValues(int [] newSet){
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        int len2= newSet.length,index=0;
        for (int i=len;i<len2+len;i++){
            values[i]=newSet[index];
            index++;
        }
        len+=newSet.length;
    }
     
    public void addSetOfValues(List<Integer> newSet,int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        int len2= newSet.size();
        
        for (int i=len+len2; i>len2;i--) //3+3=6
                values[i]=values[i-len2];
        for (int i=position+len2-1; i>=position;i--){//2>=1
            values[i]=newSet.get(len2-1);
            
            len2--;
                
        }
        len+=newSet.size();
    }
    
    public void addSetOfValues(List<Integer> newSet){
        if(len==values.length)
            throw new IllegalArgumentException("no space left");
        int len2= newSet.size(),index=0;
        for (int i=len;i<len2+len;i++){
            values[i]=newSet.get(index);
            index++;
        }
        len+=newSet.size();
    }
    public void removeValue(int position){
        if(position<0 || position>=this.values.length)
            throw new IllegalArgumentException("positionn is beyond array of values");
        for(int i=position;i<len;i++){
            values[i]=values[i+1];
        }
        len--;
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
    public boolean isSpaceLeft(){
        if(len<values.length)
            return true;
        else return false;
    }
    public int arrayLength(){
        return len;
    }
    public int[] getValues() {
        return  Arrays.copyOf(values, values.length);
    }
    
    @Override
    public String toString() {
        return  Arrays.toString(values) ;
    }  
     
     
     
     
     
     
     
     
  
     
}
