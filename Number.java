public class Number {
    public static void main(String[] args){

        try{
            int a = 10;
            int b = 0; 
            int Divide = a / b;
            System.out.println(Divide);
        }catch(ArithmeticException e ){
            System.out.println("They b is zero ! this not good.");
        }finally{
            System.out.println("This is a program .");
        }
    }
    
}
