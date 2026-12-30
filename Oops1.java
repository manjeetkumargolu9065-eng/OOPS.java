/*public class Oops1 {
 public static void main(String[] args){
Student s1 = new  Student ();
Student s2 = new Student ("rahul");
Student s3 = new Student ("mohan" ,20 );
Student s4 = new Student ("manjeet ", 25,100);
Student s5 = new Student ("biki",30,102,"JNCT");
 
System.out.println(s1.name);
System.out.println(s1.age);
System.out.println(s1.rollNo);
System.out.println(s1.college);
}
   
}
 class Student{
   String name;
    int age;
    int rollNo;
    String college;

    Student(){
   this("Unknow");
System.out.println("i am first construter");
    }

    Student(String name){
        this(name, 0);
        System.out.println("i am second constructor");
    }

    Student(String name, int age){
       this(name,age,0);
       System.out.println("i am third constructor");
    }
Student(String name, int age, int rollNo){
    this(name,age,rollNo,null);
System.out.println(" i am fourth constructor");
    }
 Student(String name, int age, int rollNo, String college){
    this.name =name;
    this.age = age;
    this.rollNo = rollNo;
    this.college = college;

    System.out.println("i am fith cons");
 }
}*/