public class task02 {
    public static double circleArea(double radius) {
        double area = 3.1416* radius * radius;
        return area;
    }

    public static double sphereVolume(double radius) {
        double volume = (4.0/3.0) * 3.1416 * radius * radius * radius;
        return volume;
    }

    public static void findSpace(int a , String b){
        if(b.equals("circle")){
            System.out.println(circleArea(a));
        }
        else if(b.equals("sphere")){
            System.out.println(sphereVolume(a));
        }
        else{
            System.out.println("Wrong Parameter");
        }

    }
    public static void main(String[] args) {
        double area = circleArea(5);
        System.out.println(area);
        double volume = sphereVolume(5);
        System.out.println(volume);
        findSpace(10,"circle");
        findSpace(5,"sphere");
    }

}
