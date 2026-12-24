public class task03 {

    // A. Returns true if 3 sides can form a triangle, otherwise false
    public static boolean isTriangle(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        if (a + b > c && b + c > a && c + a > b) {
            return true;
        } else {
            return false;
        }
    }

    
    public static void triArea(int a, int b, int c) {
        if (isTriangle(a, b, c)) {
           double s = (a + b + c) / 2.0;
            double value = s * (s - a) * (s - b) * (s - c);
            double guess = value / 2.0;
            for (int i = 0; i < 50; i++) {
                guess = (guess + value / guess) / 2.0;
            }

            System.out.println(guess);
        } else {
            System.out.println("Can't form triangle");
        }
    }

    public static void main(String[] args) {
        boolean res1 = isTriangle(7, 5, 10);
        System.out.println(res1);

        boolean res2 = isTriangle(3, 2, 1);
        System.out.println(res2);

        triArea(3, 2, 1);
        triArea(7, 5, 10);  
    }
}