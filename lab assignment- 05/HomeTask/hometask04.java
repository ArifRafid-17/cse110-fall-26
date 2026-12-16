
import java.util.Scanner;

public class hometask04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fan Message: ");
        String s = sc.nextLine();

        String msg = "";

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);
            }

            msg += ch;
        }

        int madrid = 0;
        int bayern = 0;

        boolean close = false;
        boolean destroy = false;

        for(int i = 0; i <= msg.length()-6; i++) {
            if(msg.charAt(i)=='M' && msg.charAt(i+1)=='A' &&
               msg.charAt(i+2)=='D' && msg.charAt(i+3)=='R' &&
               msg.charAt(i+4)=='I' && msg.charAt(i+5)=='D') {
                madrid++;
            }
        }

        for(int i = 0; i <= msg.length()-6; i++) {
            if(msg.charAt(i)=='B' && msg.charAt(i+1)=='A' &&
               msg.charAt(i+2)=='Y' && msg.charAt(i+3)=='E' &&
               msg.charAt(i+4)=='R' && msg.charAt(i+5)=='N') {
                bayern++;
            }
        }

        for(int i = 0; i <= msg.length()-5; i++) {
            if(msg.charAt(i)=='C' && msg.charAt(i+1)=='L' &&
               msg.charAt(i+2)=='O' && msg.charAt(i+3)=='S' &&
               msg.charAt(i+4)=='E') {
                close = true;
            }
        }

        for(int i = 0; i <= msg.length()-7; i++) {
            if(msg.charAt(i)=='D' && msg.charAt(i+1)=='E' &&
               msg.charAt(i+2)=='S' && msg.charAt(i+3)=='T' &&
               msg.charAt(i+4)=='R' && msg.charAt(i+5)=='O' &&
               msg.charAt(i+6)=='Y') {
                destroy = true;
            }
        }

        if(madrid > bayern) {
            System.out.println("Madrid Supporter");
        }
        else if(bayern > madrid) {
            System.out.println("Bayern Supporter");
        }
        else {
            System.out.println("Neutral");
        }

        if(close) {
            System.out.println("Fan expect a close match");
        }
        else if(destroy) {
            System.out.println("Fan expects a dominating victory!");
        }
        else {
            System.out.println("Hard to read the fan sentiment");
        }
    }
}