import java.util.Scanner;

public class problem1 {
    public static void main(String[] args) {

        int num;
        System.out.println("Enter a number: ");

        Scanner sc = new Scanner(System.in);
        
        num = sc.nextInt();

        if (num > 0) {
            System.out.println("The number is Positive");
        } else if (num < 0) {
            System.out.println("The number is Negative");
        } else {
            System.out.println("The number is Zero");
        }



        if (num % 2 == 0) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }

        sc.close();
    }
}
