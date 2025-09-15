package registrationandloginfeature;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationAndLoginFeature {
    private String username;
    private String password;
    private int CellNumber;
    private Object enterUsername;
    private Object enterPassword;
    
    public static boolean isValidPassword(String password) {
        if (password.length() >= 5) {
        } else {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            } else if (Character.isDigit(ch)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSpecialChar = true;
            }
        }

        return hasUppercase && hasNumber && hasSpecialChar;
    }
    
    public class PhoneNumberValidator {

    public static boolean isValidSouthAfricanNumber(String phoneNumber) {
        // Regex to match +27 followed by 9 digits starting with 6, 7, or 8
        String regex = "^\\+27[6-8][0-9]{8}$";
        return phoneNumber.matches(regex);
    }

    public static void main(String[] args) {
        // Test cases
        String[] testNumbers = {
            "+27821234567", // valid
            "+27731234567", // valid
            "+27651234567", // valid
            "+270821234567", // invalid (includes 0 after +27)
            "+2782123456",   // invalid (too short)
            "+278912345678", // invalid (too long)
            "0821234567"     // invalid (missing +27)
        };

        for (String number : testNumbers) {
            System.out.println(number + " +27... " + (isValidSouthAfricanNumber(number) ? "Valid" : "Invalid"));
        }
    }
}


    public void Registration(String username, String password, int CellNumber) {
        this.username = username;
        this.password = password;
        this.CellNumber = CellNumber;
        System.out.println("Chat App account successfully created" + username);
        //return "chat App account successfully created"
    }//end of method
     public boolean Login(String username,String password, int CellNumber){
         return this.username.equals(enterUsername)&&
                 this.password.equals(enterPassword);//will return 
         //true or false
         
                 
     }

    
}
