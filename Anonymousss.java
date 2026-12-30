public class Anonymousss {
    public  static void main(String[]arr){
     // Person p1 = new Person();
      //p1.interdouction();

      // Person p2 = new Guest();
        //p2.interdouction();

 // class ko ek hi bar bana hai to  Specal class ke liya 
 // hame log  grret method  ko direct access nahi kar sakta hai 
 // ham log ko Override  ke uder hi call kar sakta hai 
 // kyu ki ham ne object Person class ka baya hai 
        Person p3 = new Person (){
        String name = "Golu";

            @Override
            void interdouction(){
                greet();
                System.out.println("hey, am Golu" + ","+ name);
            }
              void greet(){
                 
                System.out.println("hello am the rock star");
              }
            
        }; 
        p3.interdouction();

    }    
}
class Person{
    void interdouction(){
        System.out.println("Hi, I am manjet");
    }
}

// ya class ek bar hi jab bana ho tab ya es nahi banega 
//  class Guest extends Person{
//     @Override
//     void  interdouction(){
//         System.out.println(" hello am guert");
   // }
 //}