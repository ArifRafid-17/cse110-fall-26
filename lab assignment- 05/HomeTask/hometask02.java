
import java.util.Scanner;

public class hometask02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String vowels = "";

        for(int i = s.length()-1; i >= 0; i--) {
            char ch = s.charAt(i);

            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
               ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
                vowels += ch;
            }
        }

        String result = "";
        int j = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
               ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {

                result += vowels.charAt(j);
                j++;
            }
            else {
                result += ch;
            }
        }

        System.out.println(result);
    }
}
