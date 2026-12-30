// Inner class ki baat

public class Innereee {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner =  outer. new Inner();
        inner.fun();
        Outer.Inner.fun2();
       // inner.fun2();
    }
}

class Outer {
int x = 10;
      
    class Inner {
        int x =12;
        void fun() {
         System.out.println(x);
        }
            static void fun2(){
            System.out.println("heelloo");
            
        }
    }
}