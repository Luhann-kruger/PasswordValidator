import java.util.Scanner;
/**
 * Write a description of class PasswordValidator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PasswordValidator
{
    public static void main(String[] args){
        String error1 = "The password may not contain the keywords password or 123456.";
        String error2 = "The password may not start with the keyword qwerty but it may contain it.";
        String error3 = "The password must be longer than 8 characters.";
        String error4 = "The password must contain at least one of the following special characters: $, @ or !.";
        String success = "The password is valid!";

        // Implement your password validator here!
        Scanner input =  new Scanner(System.in);
        System.out.print("Your password: ");
        String password =  input.nextLine();
        int passwordLength = password.length();
        Boolean isValid = true;
        
        if(password.contains("password") || password.contains("123456")){
            isValid = false;
            System.out.println(error1);
        } else if(password.startsWith("qwerty")){
            isValid = false;
            System.out.println(error2);
        }else if(passwordLength <= 8){
            isValid = false;
            System.out.println(error3);
        }else if(!password.contains("$") && !password.contains("@") && !password.contains("!")){
            isValid = false;
            System.out.println(error4);
        }else{
            System.out.println(success);
        }
        
        
        
        
        
    }
}