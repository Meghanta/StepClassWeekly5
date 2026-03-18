import java.util.Scanner;

class TwoDArray2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of the 2D Array: ");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = input.nextInt();
            }
        }

        int sum = 0;

        System.out.println("The elements of the 2D Array are: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
                sum += arr[i][j];
            }
            System.out.println();
        }

        System.out.println("The sum of the elements is: " + sum);

        input.close();
    }
}