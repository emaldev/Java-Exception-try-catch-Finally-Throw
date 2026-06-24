import java.util.InputMismatchException;
import java.util.Scanner;

public class Mutiplication {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        while(true){
            try{

                 System.out.println("Enter first number : ");
                 String userInput = input.next();
             
                 if (userInput.equalsIgnoreCase("exit")) { // چک می‌کنیم کاربر چی نوشته
                    break;
                }

                int num1 = Integer.parseInt(userInput);
                 
                 System.out.println("Enter second number :");
                int num2 = input.nextInt();

                if(num2 == 0){
                    System.out.println("Error: Number cannot be zero!");
                }else {
                    System.out.println("Result: " + (num1 * num2));
                }
               
            }catch( NumberFormatException | InputMismatchException e ){
                System.out.println("\"Error: Please enter a valid number!");
            }finally{
                System.out.println("Operation finished.");
            }
           

        }
        input.close();
    }
    
}
