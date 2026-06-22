public class Main {
    public static void main(String[] args){

       try{
            int[] number = {0, 1, 2, 3, 4, 5, 6, 7,8 ,9};
            System.out.println(number[10]);
        }catch(Exception e){
            System.out.println("Error: This is out of the range!");
        } finally{
           System.out.println("This is a finally method print every thing.");

        }

        CheckAge myAge = new CheckAge();
        myAge.CheckAge(19);
    }
    

    
}
