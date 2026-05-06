import java.util.Scanner;

class scanner{
    public static void main(String[] args){
            Scanner s = new Scanner(System.in);
            System.out.println("Enter your Name: ");
            String name = s.nextLine();

            System.out.println("Enter your age: ");
            int age = s.nextInt();
            System.out.println("Enter your Email: ");
            String email = s.next();
            System.out.println("Enter your Phone: ");
            int phone = s.nextInt();
            System.out.println("Enter your Gender(male/female): ");
            String gender = s.nextLine();
            s.nextLine();
            System.out.println("Enter your height(inch): ");
            Float height = s.nextFloat();
            s.nextLine();
             System.out.println("you have succesfully completed your database");
            
            

            
            
            



    }
}