public class task06 {
    public static void main(String [] args){
        String StringMarks = "101";
        int marks = 0;
        
        for(int i = 0; i<StringMarks.length(); i++){
            char c = StringMarks.charAt(i);
            int digit = c - '0';
            marks = marks *10 +digit;
        }

        if(marks>=90 && marks<=100){
            System.out.println("A");
        }
        else if(marks>=80 && marks<=89){
            System.out.println("A-");
        }
        else if(marks>=70 && marks<=79){
            System.out.println("B");
        }
        else if(marks>=60 && marks<=69){
            System.out.println("C");
        }
        else if(marks>=50 && marks<=59){
            System.out.println("D");
        }
        else{
            System.out.println("Invalid Mark");
        }
    }
}
