
import java.util.Scanner;

public class hometask03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String largest = "";
        int max = 0;
        int power = 0;

        System.out.println("Names of the spells:");

        while(true) {
            String s = sc.nextLine();

            if(s.equals("stop")) {
                break;
            }

            String spell = "";
            int sum = 0;

            for(int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {

                    if(ch >= 'a' && ch <= 'z') {
                        ch = (char)(ch - 32);
                    }

                    spell += ch;
                    sum += ch;
                }
            }

            if(spell.length() > max) {
                max = spell.length();
                largest = spell;
                power = sum;
            }
        }

        System.out.println("Largest Spell : " + largest);
        System.out.println("Power Level : " + power);
    }
}