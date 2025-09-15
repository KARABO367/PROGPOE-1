/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationandloginfeature;
import java.util.Scanner;
import static registrationandloginfeature.RegistrationAndLoginFeature.isValidPassword;
/**
 *
 * @author RC_Student_lab
 */
public class MainClass {

    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistrationAndLoginFeature obj = new RegistrationAndLoginFeature ();
        
        
        // TODO code application logic here
        System.out.println("Hey there welcome to the Chat App");
        System.out.println("=============================");
        System.out.println("Please select an option and press enter");
        System.out.println("1.Register");
        System.out.println("2.Login");
        System.out.println("3.Exit");
        System.out.println("========================");
        
        int option = scanner.nextInt();
         
        switch(option){
            
            case 1 -> {
                //Register
                System.out.println("Hi, Please enter username");
                String username = scanner.nextLine();
                
                System.out.println("Hi, Please enter password");
                String password = scanner.nextLine();
                
                System.out.println("Hi, Please enter CellNumber");
                var CellNumber= scanner.nextInt();
                
                obj.Registration(username, password,CellNumber);
            }
            case 2 -> {
                //code for login
                System.out.println("To login");
                System.out.println("Please enter username");
                String enterUsername = scanner.nextLine();
                System.out.println("please enter password");
                String enterPassword = scanner.nextLine();
                System.out.println("please enter cell phone number");
                var enterCellNumber = scanner.nextInt();
                Boolean isLogin = obj.Login(enterUsername,enterPassword,enterCellNumber);
                var username = new String("");
                if(username.length () >= 5 || !username.contains("_")){
                    System.out.println("Username is not correctly formatted,please ensure that your username contains an underscore and is no more than five characters in length");
                }else{
                    System.out.println("Username successfully captured");
                }
                String password = null;                
                if (isValidPassword(password)){
                    System.out.println("Password successfully captured");
                }else{
                    System.out.println("Invalid password. It must be at least 8 characters long and include:");
                    System.out.println("- At least one capital letter");
                    System.out.println("- At least one number");
                    System.out.println("- At least one special character");
                }
                scanner.close();
            }
            default -> System.out.println("yy");   
            }
        }
}
                
                
        
    
    

    
        
                
                 
    

