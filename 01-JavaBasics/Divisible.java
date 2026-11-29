import java.util.Scanner;
public class Divisible{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 55;

        if(num % 5 == 0 && num % 11 == 0){
            System.out.println("Divisible By 5 and 11");
        }else{
            System.out.println("Not Divisible");
        }
        sc.close();
    }
}