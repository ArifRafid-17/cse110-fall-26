
import java.util.Scanner;

public class task01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Code: ");
        String code = sc.nextLine();
        String redeemableCode = "";

        for (int i = 0; i < code.length(); i++) {
            char c1 = code.charAt(i);
            if (c1 >= 65 && c1 <= 122) {
                int ascii = (int) c1;
                if (c1 == 'A' || c1 == 'E' || c1 == 'I' || c1 == 'O' || c1 == 'U' || c1 == 'a' || c1 == 'e' || c1 == 'i' || c1 == 'o' || c1 == 'u') {
                    if (ascii >= 97) {
                        int newAscii = ascii - 32;
                        char c2 = (char) newAscii;
                        redeemableCode += c2;
                    } else {
                        int newAscii = ascii + 32;
                        char c2 = (char) newAscii;
                        redeemableCode += c2;
                    }

                }
                else{
                    redeemableCode+=c1;
                }

            } 
                else {
                redeemableCode += c1;
            }
        }

        System.out.println("Redeemable Code: " + redeemableCode);
    }
}
