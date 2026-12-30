public class Abbstraction {
   public static void main (String [] arr){
        Car car = new EcCar (); 
       car.start();
       car.accler();
       car.brack ();
   } 
} 



  abstract class Car {
     void start (){
        System.out.println("car is starting");
     }
      abstract void accler ();
      abstract void  brack ();
  } 

   class Ful extends Car {

    @Override
        void accler(){
            System.out.println("fule car accler");
        }
        @Override
        void brack(){
            System.out.println(" F car is stop");

            
        }
   }

   class EcCar extends Car {
    @Override
      void accler(){
        System.out.println("E car accler");
      }
      void brack(){
        System.out.println("E car is stop");
      }
   }
