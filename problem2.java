import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {

        int n;
        int sum = 0;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of N: ");
        n = sc.nextInt();

        System.out.println("Numbers from 1 to N:");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        System.out.println("Even numbers from 1 to N:");
        int i = 1;
        while (i <= n) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            i++;
        }

        System.out.println();

        for (int j = 1; j <= n; j++) {
            sum = sum + j;
        }

        System.out.println("Sum of numbers from 1 to N: " + sum);

        sc.close();
    }
}
