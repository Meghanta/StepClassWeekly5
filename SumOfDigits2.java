import java.util.Scanner;

class SumOfDigits2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid Number.");
            return;
        }

        int count = 0;
        int temp = number;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int[] digits = new int[count];

        for (int i = 0; i < count; i++) {
            digits[i] = number % 10;
            number /= 10;
        }

        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += digits[i];
        }

        System.out.println("Sum of Digits: " + sum);

        input.close();
    }
}