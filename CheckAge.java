public class CheckAge {

    void CheckAge(int age){
        if(age < 18){
            throw new ArithmeticException("the age is very small this is a boy not good!");
        }else{
            System.out.println("The age is large and good ");
        }
    }
    
}
