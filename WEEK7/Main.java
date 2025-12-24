package WEEK7;

 

/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args)
    {
        Student s1= new Student();
        
        s1.collegeID="np01cp20025";
        s1.name="prasun";
        s1.age=22;
       
        
        System.out.println(s1.collegeID);
        System.out.println(s1.name);
        System.out.println(s1.age);
        
        Student s2= new Student();
        s2.collegeID="np01cp20054";
        s2.name="kailash";
        s2.age=22;
        
        System.out.println(s2.collegeID);
        System.out.println(s2.name);
        System.out.println(s2.age);
        
        Student s3= new Student();
        s3.collegeID="np01cp14444";
        s3.name="Aaaran";
        s3.age=25;
        
        System.out.println(s3.collegeID);
        System.out.println(s3.name);
        System.out.println(s3.age);
        House h= new House();
        
        Book b1= new Book();
        
        b1.Title="Computing";
        b1.Author="Jeff R";
        b1.price=2500;
       
        
        System.out.println(b1.Title);
        System.out.println(b1.Author);
        System.out.println(b1.price);
        
        Book b2= new Book();
        
        b2.Title="PROGRAMMING BASICS";
        b2.Author="James Gosling";
        b2.price=3530;
       
        
        System.out.println(b2.Title);
        System.out.println(b2.Author);
        System.out.println(b2.price);
        
        
        Employee e1= new Employee();
        
        
        e1.attributesID="np02cp02";
        e1.name="Sandeep";
        e1.salary=124000;
        System.out.println(e1.attributesID+" "+ e1.name+" "+ e1.salary);
        
        Employee e2= new Employee();
        e2.attributesID="np02cp03";
        e2.name="Ram";
        e2.salary=125000;
        System.out.println(e2.attributesID+" "+ e2.name+" "+ e2.salary);
        
        Employee e3= new Employee();
        e3.attributesID="np02cp44";
        e3.name="Uzair";
        e3.salary=240000;
        System.out.println(e3.attributesID+" "+ e3.name+" "+ e3.salary);
        
        if (e1.salary > e2.salary && e1.salary> e3.salary)
        {
            System.out.println(e1.name);
        }
        if (e2.salary > e1.salary && e2.salary> e3.salary)
        {
            System.out.println(e2.name);
        }
        if (e3.salary > e2.salary && e3.salary> e2.salary)
        {
            System.out.println(e3.name);
        }
        
        Area r1 = new Area();
        Area r2 = new Area();
        
        r1.length = 10;
        r2.length = 11;
        r1.breadth = 20;
        r2.breadth = 21;
        System.out.println(r1.length);
        System.out.println(r2.length);
        System.out.println(r1.breadth);
        System.out.println(r2.breadth);
        
        r1.area();
        r2.area();

        laptop l1= new laptop("Apple",24,195000);
        laptop l2= new laptop("HP",8,95000);
        laptop l3= new laptop("Acer",16,125000);
         laptop[] l={l1,l2,l3};
         for(int i=0; i< l.length;i++)
         {
          if (l[i].ram>8)
          {
            l[i].display();  
          }
         }
         
         mobile m1= new mobile("Vivo",35000);
         mobile m2= new mobile("Samsung",18500);
         mobile m3= new mobile("One Plus",56000);
         
         m1.isAffordable();
         m2.isAffordable();
         m3.isAffordable();
         
         result re1 = new result(50,65,25);
        result re2 = new result(66, 54, 30);
        
        re1.display();
        re2.display();
        
        bankAccount ba1 = new bankAccount("Jake", 0000234, 25000);
        bankAccount ba2 = new bankAccount("Arman",0000043, 50000);
        ba1.deposit(50000);
        ba2.withdraw(300000);
        ba2.withdraw(10000);
        ba1.withdraw(2000);
        ba1.display();
        ba2.display();
        
        
        }
    }
    
        
        
        
        
        
        
        
        
        

