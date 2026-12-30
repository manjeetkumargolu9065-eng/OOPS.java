public class staticnested {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = new Outer.Inner(outer);
        inner.fun();  
    }
}

class Outer {
    static int x = 4;
    int y = 10;

    static class Inner {
        private final Outer outer;

        Inner(Outer outer) {
            this.outer = outer;
        }

        void fun() {
            System.out.println("hello");
            System.out.println(x);
            System.out.println(outer.y);
        }
    }
}

class BankAccount {
    private static class InterestCal{

    static  double caluteYearly (double principal , double rate){
     return principal* rate;
    }

    static double CalMonthly( double principal, double rate){
        return principal * rate;
    }
}



public double computeInersest(double principal){
    return  InterestCal.caluteYearly(principal, 0.08);
     
}
public double ComputInersest(double principal){
    return InterestCal.CalMonthly(principal,0.02);

}
}