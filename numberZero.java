import java.util.Scanner;



public class numberZero {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        while(true){
           
              try{
                
                System.out.println("Enter first number .");
                int number1 = input.nextInt();
                 if(number1 == -1){
                    break;
                }
                System.out.println("Enter second number: ");
                int number2 = input.nextInt();
                int Divide  = number1 / number2;
                System.out.println("This is sum number : " + "[" + Divide + "]");
                System.out.println("for exite the program enter -1 number .");
                

               }catch(ArithmeticException e){
                  System.out.println("Error: Division by zero is not allowed!");
               }catch(Exception e ){
                 System.out.println("The second number is string");
               }finally{
                  System.out.println("Finish program.");
               }
                
            }
    }
    
}
