/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author audia
 */
final public class Fraction extends Number{
    
    private final  int numerator;
    private  int denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        if(denominator==0)
            throw new IllegalArgumentException(" denominator can't be 0");
        if(denominator<0)
                throw new IllegalArgumentException(" denominator can't be negative");     
        else
            this.denominator = denominator;
            
            
        
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    
    
    public Fraction sum(Fraction fraction) {
        int numerator2 = fraction.numerator;
        int denominator2 =fraction.denominator;
        
        
        int numeratorNew = numerator2 * denominator + numerator * denominator2;
        int denominatorNew = denominator * denominator2;
        
        return new Fraction(numeratorNew, denominatorNew);
    }
    public Fraction sum(int number) {
        return sum(new Fraction(number, 1));
    }
    
    
    
    
    public Fraction minus(Fraction fraction) {
        int numerator2 = fraction.numerator;
        int denominator2 =fraction.denominator;
        
        int numeratorNew = numerator * denominator2 - numerator2 * denominator;
        int denominatorNew = denominator * denominator2;
        
        return new Fraction(numeratorNew, denominatorNew);
    }
    public Fraction minus(int number) {
        return minus(new Fraction(number, 1));
    }
    
    
    
    public Fraction multiply(Fraction fraction) {
        int numerator2 = fraction.numerator;
        int denominator2 =fraction.denominator;
        
        int numeratorNew = numerator * numerator2;
        int denominatorNew= denominator * denominator2;
        
        return new Fraction(numeratorNew, denominatorNew);
    }
    public Fraction multiply(int number) {
        return multiply(new Fraction(number, 1));
    }
    
    
    
    
    public Fraction divide(Fraction fraction) {
        int numerator2 = fraction.numerator;
        int denominator2 =fraction.denominator;
        
        int numeratorNew = numerator * denominator2;
        int denominatorNew = denominator * numerator2;
        
        return new Fraction(numeratorNew, denominatorNew);
    }


    public Fraction divide(int number) {
        return divide(new Fraction(number, 1));
    }
    
    @Override
   
    public double doubleValue() {
        return (double) numerator / denominator;
    }
    @Override
    public  float floatValue(){
        return (float) numerator / denominator;
    }
   
    @Override
     public  long longValue(){
        
        
        return (long) numerator / denominator;
     }
     @Override
     public  int intValue(){
        
        return numerator/denominator;
     }
    
    
    
    
    @Override
    public String toString() {
        return  numerator + "/" + denominator ;
    }
    
    
}
