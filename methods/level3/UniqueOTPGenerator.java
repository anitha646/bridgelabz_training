import java.util.Arrays;

public class UniqueOTPGenerator {

    public static int generate6DigitOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }

    public static boolean areOTPsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generate6DigitOTP();
        }

        System.out.println("Generated 10 OTPs: " + Arrays.toString(otps));
        System.out.println("All OTPs are unique: " + areOTPsUnique(otps));
    }
}
