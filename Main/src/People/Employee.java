
package People;

import main.Department;

public class Employee {
    
    private String humanName;
    private Department department;
    
    public Employee(String humanName, Department department){
        
        setHumanName(humanName);
        setDepartment(department);
    }

    public String getHumanName() {
        return humanName;
    }
    public void setHumanName(String humanName) {
        this.humanName = humanName;
    }
    
    
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        if(this.department!=department &&this.department!=null){
            this.department.removeEmployee(this);
        }
        this.department = department;
        if(department!=null&&!department.getEmployees().contains(this))
            this.department.addEmployee(this);
    }
    

    
    
    @Override
    public String toString(){
        if(this.getHumanName() == department.getBoss().getHumanName())
            return " "+ humanName + " начальник отдела "+department.getDepName();
        else
            return " "+ humanName + " работает в отделе "+ department.getDepName()+ ", начальник которого "+department.getBoss().getHumanName();
    }
}















//    public Employee(String humanName, Department department){
//        this.humanName = humanName;
//        this.department = department;
//        
//        department.setBoss(this);
//        
//        department.employees.add(this);
//    }
//    
//    
//    
//    
//    
//    public String getHumanName() {
//        return humanName;
//    }
//
//    public Department getDepartment() {
//        return department;
//    }
//    public String toString() {
//
//        if (department.boss == this){
//            return humanName + " - глава отдела " + department;
//        } else{
//            return humanName + " - работник в отделе " + department + ", начальника зовут " + department.boss.humanName;
//        }
//    }
//    public Employee(String humanName, Department department){
//        
//        this.humanName = humanName;
//        this.department = department;
//        department.setBoss(this);
//        department.employees.add(this.humanName);
//    
//    }
//
//    public String getHumanName() {
//        return humanName;
//    }
//
//    public Department getDepartment() {
//        return department;
//    }
//    
//    @Override
//    public String toString(){
//        if (this.equals(department.getBoss())) {
//            return humanName + " начальник отдела " + department.getDepName();
//        } else {
//            return humanName + " работает в отделе " + department.getDepName() + ", начальник которого " + department.getBoss().getHumanName();
//        }
//    }
//    
//        if(this == department.getBoss())
//            return " "+ humanName + " начальник отдела "+department.depName;
//        else
//            return " "+ humanName + " работает в отделе "+ department.depName + ", начальник которого "+department.getBoss().humanName;
//    }
//}
