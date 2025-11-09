/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import People.Employee;
import java.util.ArrayList;

import java.util.List;


  public class Department{
    private final String depName;
    private Employee boss;
    private List <Employee> employees = new ArrayList<>();

    public Department(String depName){
        this.depName = depName;

    }
   
    public void addEmployee(Employee employee){
        if(employee==null)
            return;
        if(!employees.contains(employee))
            employees.add(employee);
        if(employee.getDepartment()!=this)
            employee.setDepartment(this);
    }
    
    public void removeEmployee(Employee employee){
        if(employee==null)
            return;
        if(employees.contains(employee))
            employees.remove(employee);
        if(employee.getDepartment() == this)
            employee.setDepartment(null);
    }
    
    public Employee getBoss() {
        return boss; 
    }
    
    public void setBoss(Employee boss) {
        this.addEmployee(boss);
        this.boss=boss;
       
        
    }
    
    
    public String getDepName() {
        return depName; 
    }
    
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }
    
    public String coworkers(){
        return  employees.toString();
    }

   
    
    
    public String toString(){
        
        return " "+depName+", начальник которого "+ boss;
    }
}




























//     public Department(String depName) {
//        this.depName = depName;
//    }
//
//     
//     
//     public Employee getBoss() {
//        return new Employee(boss.getHumanName(),boss.getDepartment());
//    }
//
//    public void setBoss(Employee boss) {
//         if(boss.department.depName!= this.depName)
//            throw new IllegalArgumentException("He is not an employee int his department");
//        else
//            this.boss = new Employee(boss.getHumanName(),boss.getDepartment());
//    }
//
//    public String getDepName() {
//        return depName;
//    }
//
//    
//    
//    
//    
//    
//    
//    
//    public String toString() {
//
//        return depName;
//    }
//
//    public String coworkers() {
//
//        return employees.toString();
//    }
    
//    public Department(String depName) {
//        this.depName = depName;
//        this.employees = new ArrayList<>();
//    }
//
//    public String getDepName() {
//        return depName;
//    }
//
//    public Employee getBoss() {
//        return boss;
//    }
//
//    public void setBoss(Employee boss) {
//        this.boss = boss;
//    }
//
//    


