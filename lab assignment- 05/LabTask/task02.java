
import java.util.Scanner;

public class task02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("String1: ");
        String s1 = sc.nextLine();
        System.out.print("String2: ");
        String s2 = sc.nextLine();
        boolean flag = false;

        String finalPrefix = "";
        int i = 0;
        while (i < s1.length() && i < s2.length()) {
            if(s1.charAt(i) == s2.charAt(i)){
            finalPrefix += s1.charAt(i);
            flag  = true;
            i++;
            }
            else{
                break;
            }
        }

        if(!flag){
            System.out.println("There is no common prefix between the input strings.");
        }
        else{
            System.out.println(finalPrefix);
        }
    }
}
