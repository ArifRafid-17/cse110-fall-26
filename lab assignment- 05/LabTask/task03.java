import java.util.Scanner;
public class task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("text: ");
        String text = sc.nextLine();
        System.out.print("startIndex: ");
        int sI = sc.nextInt();
        System.out.print("endIndex: ");
        int eI = sc.nextInt();
        String finalText = "";

        for(int i = sI ; i <=eI; i++){
            finalText+= text.charAt(i);
        }

        System.out.println(finalText);

    }
}
