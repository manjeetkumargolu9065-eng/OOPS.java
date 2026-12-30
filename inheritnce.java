 


 public class inheritnce {
    public void mian (String [] arr){
    
EngineeringStudent en = new EngineeringStudent ();

en.lab();
en.markAttendence();


    }
    
}
class Student{
    String name;
    int age;

    void markAttendence(){
        System.out.println("Attendencr marked");

    }
} 
class EngineeringStudent extends Student{
    void lab(){

        System.out.println("Lab Attentence");
    }

}
