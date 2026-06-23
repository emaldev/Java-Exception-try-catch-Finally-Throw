import java.util.Scanner;
import java.util.InputMismatchException;

public class Calculator{
    public static void main(String[] args){

        try{
            Scanner input = new Scanner(System.in);
            System.out.println("Enter a number :");
            int number  = input.nextInt();
        }catch(InputMismatchException e){
            System.out.println("Please enter number .");
        }finally{
            System.out.println("finish. ");
            
        }
       
       
    }
}