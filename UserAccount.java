import java.util.Scanner;

public class UserAccount{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter your first name: ");
        String firstName = sc.nextLine().trim();

        System.out.print(" Enter your last name: ");
        String lastName = sc.nextLine().trim();

        System.out.print(" Enter your year of birth: ");
        String YOB = sc.nextLine().trim();

        String Username = firstName.substring(0,Math.min(3,firstName.length()))+ lastName.substring(0,Math.min(3,lastName.length())) + YOB;

        System.out.println("Your Username is : " + Username);

        System.out.print("Enter your email: ");
        String email = sc.nextLine().trim();

        if (email.contains("@") && email.contains(".")){
            System.out.println("Your email is valid ");
        }else{
            System.out.println("Invalid Email");
        }
        sc.close();
    }
}