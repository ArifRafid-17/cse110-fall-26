
public class task01 {
    public static void evenChecker(int num) {
        if (num % 2 == 0) {
            System.out.println("Even!!");
        } else {
            System.out.println("Odd!!");
        }
    }

    public static boolean isEven(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isPos(int num) {
        if (num > 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void sequence(int num){
        if(num>0){
            for(int i=0;i<=num;i++){
                if(isEven(i)){
                    System.out.print(i + " ");
                }
            }
        }
        else{
            for(int i= num ; i<=0;i++){
                if(!isEven(i)){
                    System.out.print(i + " ");
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        evenChecker(10);
        boolean result = isEven(9);
        System.out.println(result);
        boolean posResult = isPos(-5);
        System.out.println(posResult);
        sequence(10);
        sequence(-7);

    }
}
