import java.util.Scanner;
public class AreaofRectangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = 10;
        int breadth = 5;
        
        int area = length * breadth;
        System.err.println("Area of rectangle is :" + area);

        sc.close();

    }
}