public class Static {
    public static void main(String []arr){
Student s1 = new Student  ("addit", 28, 100);
Student s2 = new Student ("golu",22,200);
Student s3 = new Student ("viki", 21,300);


  // (normal static ; )

//Student.college = "Jnct";

System.out.println(s1.name +", " +  s1.age  +",  "+ s1.rollNo +" , "+ s1.college  );
System.out.println(s2.name +", " +  s2.age  +",  "+ s2.rollNo +" , "+ s2 .college  );
System.out.println(s3.name +", " +  s3.age  +",  "+ s3.rollNo +" , "+ s3.college  );
    }
    
}
class Student {
    String name;
    int age;
    int rollNo;
     static String college;

     Student(String name, int age, int rollNo){
      this.name = name;
      this.age = age;
      this.rollNo = rollNo;
     }

      //Static block;

     static {
        college = "jnct"; 
     }
    }