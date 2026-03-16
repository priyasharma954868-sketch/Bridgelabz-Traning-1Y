import java.util.HashSet;

public class OTPGenerator {
    public static int generateOTP() {
        return (int)(Math.random() * 900000) + 100000;
    }
    public static boolean areOTPsUnique(int[] otps) {
        HashSet<Integer> set = new HashSet<>();

        for (int otp : otps) {
            set.add(otp);
        }

        return set.size() == otps.length;
    }

    public static void main(String[] args) {

        int[] otpArray = new int[10];
        for (int i = 0; i < 10; i++) {
            otpArray[i] = generateOTP();
            System.out.println("Generated OTP " + (i + 1) + ": " + otpArray[i]);
        }
        if (areOTPsUnique(otpArray)) {
            System.out.println("All 10 OTPs are unique.");
        } else {
            System.out.println("Duplicate OTP found.");
        }
    }
}																																																																																																																																																																																																																																																																																																																																													