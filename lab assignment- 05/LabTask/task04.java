import java.util.Scanner;

public class task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String word = "";

        System.out.println("The words are:");

        for (int i = 0; i <= s.length(); i++) {

            if (i == s.length() || !(s.charAt(i) >= 'A' && s.charAt(i) <= 'z')) {

                String result = "";

                for (int j = 0; j < word.length(); j++) {
                    if (j == 0 || word.charAt(j) != word.charAt(j - 1)) {
                        result += word.charAt(j);
                    }
                }

                if (word.length() > 0) {
                    System.out.println(result);
                }

                word = "";

            } 
            else {
                word += s.charAt(i);
            }
        }
    }
}