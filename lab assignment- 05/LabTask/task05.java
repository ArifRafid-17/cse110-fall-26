import java.util.Scanner; 
public class task05 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Upside Down: ");
        String text = sc.nextLine();
        String finalResult = "";

        for(int i = 0 ; i <text.length(); i++){
            char c = text.charAt(i);

            if(c=='^'){
                finalResult+='v';
            }
            if(c=='3'){
                finalResult+='e';
            }
            if(c=='@'){
                finalResult+='a';
            }
            if(c=='_'){
                finalResult+=' ';
            }

            if(c>='a' && c<='z'){
                if(c=='z'){
                    c='a';
                    finalResult+=c;
                }
                else{
                    c+=1;
                    finalResult+=c;
                }
            }
        }

        System.out.println("Hawkings: "+ finalResult);
    }
}
