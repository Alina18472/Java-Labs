/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import Weapon.Gun;
import People.Student;
import People.Employee;
import People.Human;
import DataStruct.UniqueStrings;
import DataStruct.Secret;
import DataStruct.Node;
import DataStruct.MutableArray;
import DataStruct.ImmutableListOfValues;
import DataStruct.FixMaximum;
import Geometry.Triangle;
import Geometry.Square;
import Geometry.Rectangle;
import Geometry.Point3D;
import Geometry.Point2D;
import Geometry.Point1D;
import Geometry.Point;
import Geometry.Line;
import Geometry.BrokenLine;
import Animals.Sparrow;
import Animals.Parrot;
import Animals.Cuckoo;
import Animals.Bird;
import Animals.Cat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author audia
 */
public class Test {
    
    public static void Student3(){
        Student st1= new Student("Вася",3,4,5);//1
        Student st2= new Student("Петя",null);//2
        
//        Student st3= new Student("Андрей",st3Grades);
        
//        st2.grades=st1.grades;
       
        
        
        
    
        
        System.out.println(st1); 
        System.out.println(st2);
//        System.out.println(st3);
    }
    
    public static void BrokenLine3(){
        Point p1= new Point(1,5);
        Point p2= new Point(2,8);
        Point p3= new Point(5,3);
        Point p4= new Point(2,-5);
        Point p5= new Point(4,-8);
        
        
      
        Point [] points1 = {p1,p2,p3}; 
        Point [] points2 = {points1[0],p4,p5,points1[points1.length - 1]};
        
        BrokenLine line1 = new BrokenLine(points1);
        BrokenLine line2 = new BrokenLine(points2);
        
        System.out.println(line1);
        System.out.println(line2);
        
//        p1.getX()=213;
//        p1.getY()=425;
        
        System.out.println(line1);
        System.out.println(line2);
    }
    public static void City3(){
        City c= new City("C");
        City d= new City("D");
        City n= new City("N");
        City l= new City("L");
        
        Way w1= new Way(d,4);
        Way w2= new Way(n,5);
        Way w3= new Way(l,50);
        Way [] waysC = {w1,w2};
//        c.setWay(waysC);
        System.out.println(c);
//        
////        City a= new City("A",waysC);
//        System.out.println(a);
//        
////        a.addWay(w3);
//        System.out.println(a);
//        
//        a.removeWay(w1);
//        System.out.println(a);
//        
        
//        City d= new City("D");
//        City b= new City("B");
//        City e= new City("E");
//        City f= new City("F");
//        City a= new City("A");
//        
//        
//       
//        ArrayList<Way> waysC = new ArrayList<>(Arrays.asList(new Way(d,4),new Way(b,3)));
//        ArrayList<Way> waysD = new ArrayList<>(Arrays.asList(new Way(c,4),new Way(e,2),new Way(a,6)));
//        ArrayList<Way> waysB = new ArrayList<>(Arrays.asList(new Way(c,3),new Way(f,1),new Way(a,5)));
//        ArrayList<Way> waysE = new ArrayList<>(Arrays.asList(new Way(f,2),new Way(d,2)));
//        ArrayList<Way> waysF = new ArrayList<>(Arrays.asList(new Way(a,1),new Way(b,1),new Way(a,2)));
//        ArrayList<Way> waysA = new ArrayList<>(Arrays.asList(new Way(d,6),new Way(f,1),new Way(b,5)));
//        
//        c.setWay(waysC);
//        d.setWay(waysD);
//        b.setWay(waysB);
//        e.setWay(waysE);
//        f.setWay(waysF);
//        a.setWay(waysA);
//        Way w1=new Way(a,121);
        
        
        
      
//        System.out.println(c);
////        System.out.println(d);
////        System.out.println(b);
////        System.out.println(e);
////        System.out.println(f);
////        System.out.println(a);
////        System.out.println(l);
//        c.addNewWay(w1);
//        System.out.println(c);
    }
    public static void Employee3(){

        Department dep1 = new Department("IT");
        Department dep2 = new Department("Design");
        Employee e1 = new Employee("Петров", dep2);
        Employee e2 = new Employee("Козлов", dep1);
        Employee e3 = new Employee("Сидоров", dep2);
        dep1.setBoss(e2);
        dep2.setBoss(e3);
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println("");
        System.out.println("Сотрудники отдела Design: " + dep2.coworkers());

    }
    
    public static void Line4(){
        Point p1=new Point(1,3);
        Point p2 = new Point(23,8);
        Point p3=new Point(5,10);
        Point p4 = new Point(25,10);
        Line line1 = new Line(p1,p2);
        
        Line line2 = new Line(p3,p4);
        Line line3 = new Line(p1,p4);
        
        Line line5 = new Line(1,2,3,4);

        
    }
   
    public static void Clock4(){
        Clock c1 =new Clock(1000000);
        Clock c2 =new Clock(1,388,120000);
        System.out.println(c1);
        System.out.println(c2);

    }
    public static void Name4(){
//        Клеопатра
//Александр Сергеевич Пушкин
//Владимир Маяковский
//Христофор Бонифатьевич
    Name n1 = new Name("Клеопатра");
    Name n2 = new Name("Александр","Сергеевич","Пушкин");
    Name n3 = new Name("Владимир", "Маяковский");
    Name n4 = new Name("Христофор", "Бонифатьевич");
     System.out.println(n1);
     System.out.println(n2);
     System.out.println(n3);
     System.out.println(n4);
                
    }
    public static void Human4(){
    Human h1 = new Human("Лев",170);
    Name n2 = new Name("Сергей","Пушкин");
    Human h2 = new Human(n2,168,h1);
    Human h3 = new Human("Александр",167,h2);
    System.out.println(h1);
    System.out.println(h2);
    System.out.println(h3);
    
}
    public static void Student4(){
        Student st1= new Student("Вася", 3, 4, 5);
        Student st2 = new Student("Максим");
        int [] grades3 ={3,3,2};
       
        System.out.println(st1);
        System.out.println(st2);
    }
    
    
    public static void BrokenLine4(){
        Point p1= new Point(1,5);
        Point p2= new Point(2,8);
        Point p3= new Point(5,3);
        Point p4= new Point(2,-5);
        Point p5= new Point(4,-8);
        
        
      
        Point [] points1 = {p1,p2,p3}; 
        
        
        BrokenLine line1 = new BrokenLine(points1);
        BrokenLine line2 = new BrokenLine(p2,p3,p5);
        
        BrokenLine line3 = new BrokenLine();
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
       
    }
    public static void Gun5(){
        Gun g1 = new Gun(3);
        g1.shoot();
        g1.shoot();
        g1.shoot();
        g1.shoot();
        
    }
    public static void Cat5(){
        Cat cat1= new Cat("Васька");
        cat1.meow();
        cat1.meow(5);
    }
    public static void Line5(){
        Point p1 = new Point(1,1);
        Point p2 = new Point(10,15);
        Line line = new Line(1,1,10,15);
        Line line2 = new Line(p1,p2);
        System.out.println(line.lineLength());
        System.out.println(line2.lineLength());
    }
    public static void Clock5(){
        Clock c1= new Clock(34056);
        Clock c2= new Clock(4532);
        Clock c3= new Clock(123);
        
        System.out.println(c1.hours());
        System.out.println(c2.minutes());
        System.out.println(c3.seconds());
    }
    public static void Fraction5(){
        Fraction f1 = new Fraction(1, 1);
        Fraction f2 = new Fraction(5, 5);
        Fraction f3 = new Fraction(2, 4);
        
        System.out.println(f1+" + "+f2+" = "+f1.sum(f2));
        System.out.println(f1+" - "+f2+" = "+f1.minus(f2));
        System.out.println(f1+" * "+f2+" = "+f1.multiply(f2));
        System.out.println(f1+" / "+f2+" = "+f1.divide(f2));
        
        
        System.out.println(f1.sum(f2).divide(f3).minus(5));
    }
    public static void Student5(){
        Student st1 = new Student("Вася", 3, 4, 5, 4);
        Student st2 = new Student("Петя", 5, 5, 5, 5);
        st1.excellentStudent();
        st2.excellentStudent();
        System.out.println(st1.arithmeticMean());
        System.out.println(st2.arithmeticMean());
    }
    public static void BrokenLine5(){
        Point p1 = new Point(1, 5);
        Point p2 = new Point(2, 8);
        Point p3 = new Point(5, 3);
        Point p4 = new Point(5, 15);
        Point p5 = new Point(8, 10);
        Point p6 = new Point(11, 3);
        Point p7 = new Point(12, 5);
        
        Point [] points1 = {p1,p2,p3}; 
        Point [] points2 = {p4,p5}; 
          
        BrokenLine line1 = new BrokenLine(points1);
        line1.addPoints(points2);
        line1.addPoints(p6,p7);
        System.out.println(line1);
        System.out.println(line1.brokenLineLength());
//        int len=line1.points.length;
//        System.out.println(len);
//        Point pp=line1.points[len-1];
//        System.out.println(pp);
       
    }
    public static void Square5(){
        Square square1= new Square(5,3,23);
        System.out.println(square1);
        BrokenLine line1= square1.BrokenLine();
        System.out.println(line1);
        System.out.println(line1.brokenLineLength());
       
//       line1.points[line1.points.length-1].x=15;
//       line1.points[line1.points.length-1].y=25;
//      
//        System.out.println(line1);
 
    }
    public static void House6(){
        House h1 =new House(67);
        h1.setN(34);

        System.out.println(h1);
    }
    public static void Clock6(){
        Clock c1= new Clock(34056);
       
        System.out.println(c1);
        c1.setSec(34343434);
        
        System.out.println(c1);
        
       
    }
    public static void Square6(){
        Square square1= new Square(5,3,23);
        System.out.println(square1);
        BrokenLine line1= square1.BrokenLine();
        System.out.println(line1);
        System.out.println(line1.brokenLineLength());
       
    
    
    }
    
     public static void Fraction6(){
        Fraction f1 = new Fraction(1, 1);
        Fraction f2 = new Fraction(5, 5);
        Fraction f3 = new Fraction(2, 4);
        
//        System.out.println(f1+" + "+f2+" = "+f1.sum(f2));
//        System.out.println(f1+" - "+f2+" = "+f1.minus(f2));
//        System.out.println(f1+" * "+f2+" = "+f1.multiply(f2));
//        System.out.println(f1+" / "+f2+" = "+f1.divide(f2));
//        
//        
//        System.out.println(f1.sum(f2).divide(f3).minus(5));
        Fraction f4 = f1.sum(f3);
        System.out.println(f4.doubleValue());
        
    }
      public static void Gun6(){
        Gun g1 = new Gun(3,7);
        g1.shoot();
        g1.shoot();
        g1.shoot();
        
        g1.shoot();
        g1.shoot();
        
        g1.load(8);
        
        g1.shoot();
        g1.shoot();
        
        g1.unload();
        g1.shoot();
        
    }
    
     public static void Line6(){
        Point p1 = new Point(1,1);
        Point p2 = new Point(10,15);
        Line line = new Line(1,1,10,15);
        Line line2 = new Line(p1,p2);
        System.out.println(line.lineLength());
        System.out.println(line2.lineLength());
    } 
      
    public static void Name6(){

    Name n1 = new Name("Клеопатра");
    Name n2 = new Name("Александр","Сергеевич","Пушкин");
    Name n3 = new Name("Владимир", "Маяковский");
    Name n4 = new Name("Христофор", "Бонифатьевич");
     System.out.println(n1);
     System.out.println(n2);
     System.out.println(n3);
     System.out.println(n4);
                
    }
    public static void Human6(){
        Human h1 = new Human("Лев",170);
        Name n2 = new Name("Сергей","Пушкин");
        Human h2 = new Human(n2,168,h1);
        Human h3 = new Human("Александр",167,h2);
        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);
        System.out.println(h3.getFullName());
        System.out.println(h3.getFather());
    
}    public static void Student6(){
        Student st1 = new Student("Вася", 3, 4, 5, 4);
        Student st2 = new Student("Петя", 5, 5, 5, 5);
        st1.excellentStudent();
        st2.excellentStudent();
        List<Integer> gr=st1.getGrades();
        gr.set(0, 99);
//        st2.setGrades(99);
        System.out.println(st1.arithmeticMean());
        System.out.println(st2.arithmeticMean());
        System.out.println(st1);
        System.out.println(st2);
        
    }
     public static void Employee6(){

        Department dep1 = new Department("IT");
        Department dep2 = new Department("Design");
        Employee e1 = new Employee("Петров", dep2);
        Employee e2 = new Employee("Козлов", dep1);
        Employee e3 = new Employee("Сидоров", dep2);
        Employee e4 = new Employee("Дорогин", dep2);
        Employee e5 = new Employee("Томов", dep2);
        dep1.setBoss(e2);
        dep2.setBoss(e3);
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println("");
        System.out.println("Сотрудники отдела Design: " + dep2.coworkers());
        dep2.setBoss(e5);
        System.out.println("Сотрудники отдела Design: " + dep2.coworkers());
         System.out.println("");
        e4.setDepartment(dep1);
        System.out.println("Сотрудники отдела Design: " + dep2.coworkers());
        System.out.println("Сотрудники отдела Design: " + dep1.coworkers());

    }
public static void City6(){
        City c= new City("C");
        City d= new City("D");
        City n= new City("N");
        City l= new City("L");
        CityWithWayBack z =new CityWithWayBack("Z");
        CityWithWayBack p =new CityWithWayBack("P");
        Way wZ= new Way(p,45);
        z.addNewWay(wZ);
        System.out.println(z);
        System.out.println(p);
        
//        Way w1= new Way(d,4);
//        Way w2= new Way(n,5);
//        Way w3= new Way(l,50);
//        Way w4= new Way(l,5);
//       
//        System.out.println(c);
////        
//       City a= new City("A");
//        a.addNewWay(w1);
//        a.addNewWay(w2);
//        a.addNewWay(w3);
//        
//        System.out.println(a);
//        a.addNewWay(w4);
//        System.out.println(a);
//       
//        a.removeWay(w4);
//         System.out.println(a);
    
}
    public static void ImmutableListOfValues21(){
        ImmutableListOfValues v1 = new ImmutableListOfValues(1, 2, 3, 4, 5);
        

        List<Integer> list = Arrays.asList(3,54,65);
        ImmutableListOfValues v2 = new ImmutableListOfValues(list);
        

        int[] array = {11, 12, 13, 14, 15};
        ImmutableListOfValues v3 = new ImmutableListOfValues(array);
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
        System.out.println(v1.valueFromPositionN(4));
        v1.replaceValue(4, 120);
        System.out.println(v2.arrayIsEmpty());
        System.out.println(Arrays.toString(v1.getValues()));
        
        
    }
    public static void FixMaximum21(){
        List<Integer> list = Arrays.asList(3,54,65);
        FixMaximum v1= new FixMaximum(15);
        FixMaximum v3= new FixMaximum(15);
        int [] v2={5,6,7};
        v1.addNewValue(1);
        v1.addNewValue(2);
        v1.addNewValue(3);
        v1.addNewValue(4);
         System.out.println(v1);
        v1.addSetOfValues(v2, 3);
        System.out.println(v1);
        
        System.out.println("");
        v3.addNewValue(1);
        v3.addNewValue(1);
        v3.addNewValue(1);
        v3.addNewValue(1);
        
        
        System.out.println(v3);
        v3.addSetOfValues(list,2);
        System.out.println(v3);
        v3.removeValue(3);
        System.out.println(v3);
    }
    public static void MutableArray21(){
        
        MutableArray v1= new MutableArray(1,1,1,1,1,1);
        MutableArray v3= new MutableArray(2,2,2,2,2);
        List<Integer> list = Arrays.asList(33,54,65);
        int [] v2={3,3,3};
        System.out.println(v1);
        v1.addNewValue(2,1);
        v1.addSetOfValues(v2);

        System.out.println(v1);
        v1.removeValue(1);
        System.out.println(v1);
        System.out.println(v3);
        v3.addSetOfValues(list,2);
        System.out.println(v3);
        
    }
    public static void UniqueStrings21(){
        UniqueStrings val1= new UniqueStrings();
        UniqueStrings val2= new UniqueStrings();
        String [] val3={"Дима","Костя","Матвей"};
        val1.addNewValue("Петя");
        val1.addNewValue("Леша");
        val1.addNewValue("Аня");
        val1.addNewValue("Петя");
        System.out.println(val1);
        val2.addNewValue("Катя");
        val2.addNewValue("Миша");
        val2.addNewValue("Аня");
        val2.addNewValue("Петя");
        
        val1.addNewSetOfValues(val3);
        System.out.println(val1);
        val1.removeSetOfValues(val3);
        System.out.println(val1);
    }
    public static void Secret21(){
        Secret s1 = new Secret("Коля","у него беды с башкой и в нем живет двадцать три личности");
        System.out.println(s1.getSecretText().length());
        System.out.println(s1);
        Secret s2 = new Secret(s1,"Леша");
//        Secret S = new Secret(s1,"leva");
       
        Secret s3 = new Secret(s2,"Петя");
        Secret s4 = new Secret(s3,"Тоша");
        Secret s5 = new Secret(s4,"Саша");
        System.out.println(s2);
//        System.out.println(S);
      
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        System.out.println(s5.howManyMoreKnows());
//        
//        
        System.out.println(s5.getSecrets());
//       
//        System.out.println(s4.getNameOfPerson(2));
//       
    }
    public static void PhoneBook21(){
        
    }
    public static void Node21(){
         Node root = new Node();
        root.addValue(3);
        root.addValue(5);
        root.addValue(4);
        root.addValue(7);
        root.addValue(1);
        root.addValue(2);

        System.out.println(root.toString());
    }
    public static void Route21(){
        City c= new City("C");//C->B
        City d= new City("D");
        City n= new City("N");
        City l= new City("L");
        City t= new City("T");
        City a= new City("A");
        City b= new City("B");//A->B
        Way w1= new Way(a,5);
        //a->d
        Way w2= new Way(d,4);
        //d->n
        Way w3= new Way(n,6);
        //n->c, n->t
        Way w4= new Way(c,8);
        Way w41= new Way(t,2);
        
        //c->b
        Way w5= new Way(b,3);
        Way w6= new Way(l,3);
     
        a.addNewWay(w2);
        d.addNewWay(w3);
        n.addNewWay(w4);
        n.addNewWay(w41);
        c.addNewWay(w5);
//        t.addNewWay(w5);
        b.addNewWay(w6);
//        
//        System.out.println(a);
//        Route r1 = new Route(a,b);
//        System.out.println(r1.getCities());
    }
    public static void Bird32(){
        Bird sparrow = new Sparrow();
        sparrow.song(); 
        
        Bird cuckoo = new Cuckoo();
        cuckoo.song(); 
        
        Bird parrot = new Parrot("Конец грядет");
        parrot.song(); 
    }
    public static void Shape34(){
        Rectangle square = new Rectangle(3,4,6);
        Point p1 = new Point(4,7);
        Point p2 = new Point(6,1);
        Point p3 = new Point(8,4);
        
        Rectangle rec1 = new Rectangle(p1,10,2);
        Rectangle rec2 = new Rectangle(9,5,10,2);
        System.out.println(rec1 + "    " + rec1.getBrokenLine().brokenLineLength());
        System.out.println(rec2+ "    " + rec2.getBrokenLine());
        System.out.println(square+ "    " +square.getBrokenLine());
        
        Triangle tr1 = new Triangle(p1,p2,p3);
        System.out.println(tr1+ " "+ tr1.calculateArea());
        
    }
    
    public static void SuperPoint35(){
        Point1D point1= new Point1D(3);
        Point3D point2= new Point3D(4,2,5);
        Point2D point3= new Point2D(3,2);
        
        point1.setColor("красный");
        point2.setTime("11.00");
        point3.setTime("15:35");
        point3.setColor("желтый");
        System.out.println(point1);
        System.out.println(point2);
        System.out.println(point3);
        System.out.println(" ");
      
////        
//        SuperPoint sPoint1= new SuperPoint(point2);
//        
//        SuperPoint sPoint2= new SuperPoint(point3);
//        System.out.println(sPoint1);
//        System.out.println(sPoint2);
//       
    }
}
