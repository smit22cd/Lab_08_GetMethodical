import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String ssnPattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String mNumPattern = "^(M|m)\\d{5}$";
        String menuPattern = "^[OoSsVvQq]$";

        String ssn = SafeInput.getRegExString(in, "Enter your SSN (XXX-XX-XXXX)", ssnPattern);
        System.out.println("Your SSN is: " + ssn);

        String mNum = SafeInput.getRegExString(in, "Enter your UC M-Number (MXXXXX)", mNumPattern);
        System.out.println("Your M-Number is: " + mNum);

        String menuChoice = SafeInput.getRegExString(in, "Enter a menu choice (O, S, V, Q)", menuPattern);
        System.out.println("Your choice is: " + menuChoice);
    }
}