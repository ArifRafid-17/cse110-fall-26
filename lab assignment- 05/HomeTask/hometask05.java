
import java.util.Scanner;

public class hometask05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();

        int i = s.length()-1;
        int count = 0;

        while(i >= 0 && s.charAt(i)==' ') {
            i--;
        }

        while(i >= 0 && s.charAt(i)!=' ') {
            count++;
            i--;
        }

        System.out.println(count);
    }
}