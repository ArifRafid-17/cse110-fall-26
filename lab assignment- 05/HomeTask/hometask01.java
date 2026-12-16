
import java.util.Scanner;

public class hometask01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Message: ");
        String s = sc.nextLine();

        int max = 0;

        for(int i = 0; i < s.length()-1; i++) {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i+1);

            if(ch1 >= '0' && ch1 <= '9' && ch2 >= '0' && ch2 <= '9') {
                int num = (ch1-'0')*10 + (ch2-'0');

                if(num > max) {
                    max = num;
                }
            }
        }

        System.out.println("2-Digit PIN: " + max);
    }
}