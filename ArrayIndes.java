import java.util.Scanner;
public class ArrayIndes {
    public static void main(String[] args){
        try{
            Scanner input = new Scanner(System.in);
            int[] num = {10, 20, 30, 40};

            System.out.println("Enter an index(0 to 4) :");
            int number = input.nextInt();
            System.out.println(num[number]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index out of range! Please enter a valid index.");
        }finally{
             System.out.println("Program finished.");
        }
    }
    
}
