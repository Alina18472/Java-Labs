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
public class ImmutableListOfValues {
    private final int [] values;

    public ImmutableListOfValues(int...values) {
        this.values = Arrays.copyOf(values, values.length);
    }
    public ImmutableListOfValues(List<Integer> values) {
        this.values = new int[values.size()];
        for (int i=0;i<values.size();i++)
            this.values[i]=values.get(i);
        
        
    }
    public int[] getValues() {
        return  Arrays.copyOf(values, values.length);
    }
    
    public int valueFromPositionN(int n){
        int res;
        if(n<0 || n>=this.values.length)
            throw new IllegalArgumentException("n is beyond array of values");
        res= this.values[n];
        return res;
    }
    public int replaceValue(int n,int newValue){
        
        if(n<0 || n>=this.values.length)
            throw new IllegalArgumentException("n is beyond array of values");
        this.values[n]=newValue;
        return this.values[n];
    }
    public boolean arrayIsEmpty(){
        if(this.values.length==0)
            return true;
        else
            return false;
    }
    public int arrayLength(){
        return values.length;
    }
    
    @Override
    public String toString() {
        return "[" + Arrays.toString(values) + ']';
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
