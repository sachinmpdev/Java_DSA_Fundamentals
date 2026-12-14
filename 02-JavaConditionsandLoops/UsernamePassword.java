public class UsernamePassword{
    public static void main(String[] args) {
        String username = "admin";
        String password = "12345";

        if(username.equals("admin")){
            if(password.equals("12345")){
                System.out.println("Login Sucessful");
            }else{
                System.out.println("Wrong Password");
            }
        }else{
            System.out.println("Wrong Username");
        }
    }
}
