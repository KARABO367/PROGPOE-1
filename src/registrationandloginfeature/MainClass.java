/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationandloginfeature;
import java.util.Scanner;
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
        System.out.println("Exit");
        System.out.println("========================");
        
        int option = scanner.nextInt();
         
        switch(option){
            
            case 1:
                //Register
                System.out.println("Hi, Please enter email");
               String username = scanner.nextLine();
               
               System.out.println("Hi, Please enter password");
               String password = scanner.nextLine();
               
               System.out.println("Hi, Please enter cell number");
               String password = scanner.nextLine();
               

               obj.Registration(username, password,cell number);
        }
    }
    
}
