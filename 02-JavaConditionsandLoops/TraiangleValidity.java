public class TraiangleValidity{
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 25;
    
        if(a+b > c && a+c > b && b+c > a){
              System.out.println("Valid Triangle");
            }else{
            System.out.println("InValid Triangle");
            }
    }
}
