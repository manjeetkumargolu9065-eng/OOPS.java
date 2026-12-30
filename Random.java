
public class Random {
    public static void main(String[] args) {
        java.util.Random random = new java.util.Random();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            otp.append(random.nextInt(10));
        }

        System.out.println(otp);
    }
}
