import java.util.Scanner;

public class problem3 {

    static int add(int a, int b) {
        return a + b;
    }

    static boolean isEven(int number) {
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    static long findFactorial(int number) {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter a number to check even and factorial: ");
        int n = sc.nextInt();

        int sum = add(a, b);
        boolean evenResult = isEven(n);
        long factorial = findFactorial(n);

        System.out.println("Sum = " + sum);

        if (evenResult) {
            System.out.println(n + " is Even");
        } else {
            System.out.println(n + " is Odd");
        }

        System.out.println("Factorial of " + n + " = " + factorial);

        sc.close();
    }
}
