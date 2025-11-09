/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package People;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

/**
 *
 * @author audia
 */
public class Student {
    private String name;
    private List<Integer> grades = new ArrayList<>();
    
    
    public Student(String name, int...grades) {
        setName(name);
        setGrades(grades);
        
        
    }

    public List<Integer> getGrades() {

        return new ArrayList<>(grades);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrades(int...grades) {
        
        for(int x:grades){
            if(x<2||x>5)
                throw new IllegalArgumentException("grages are incorrect");
            else
                this.grades.add(x);
        }
        
    }
    
    
    public double  arithmeticMean(){
        double sum = 0,average;
        for(int x:grades) {
            sum += x;
        }
        average=sum/grades.size();
        return average;
    }
    public boolean excellentStudent(){
        int flag=1;
        for(int x:grades) 
            if (x !=5) 
                flag=0;
        if(grades!=null&&flag==1)
            return true;
        else return false;
    }
    
    @Override
    public String toString() {
        if(grades.size()>0)
            return "Студент "+name+ " с оценками" + grades;
        else 
            return "Студент "+ name;
    }
    
}
