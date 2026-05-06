

public class LargestOfTwo {
    public static void main(String[] args) {
        int a = 30;
        int b = 50;

        if (a > b) {
            System.out.println("Largest number: " + a);
        } else if (b > a) {
            System.out.println("Largest number: " + b);
        } else {
            System.out.println("Equal");
        }
    }
}