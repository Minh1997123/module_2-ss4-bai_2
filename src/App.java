import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scnaner = new Scanner(System.in);

        System.out.print("Nhap so hang cua mang: ");
        int row = Integer.parseInt(scnaner.nextLine());
        System.out.print("Nhap so cot cua mang: ");
        int col = Integer.parseInt(scnaner.nextLine());

        int[][] numberArray = new int[row][col];

        int totalEven = 0;
        int totalOdd = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("Phan tu [%d][%d]: ", i, j);
                int number = Integer.parseInt(scnaner.nextLine());
                if (number % 2 == 0) {
                    totalEven += number;
                } else {
                    totalOdd += number;
                }
                numberArray[i][j] = number;
            }
        }

        System.out.printf("Tong cac so chan la: %d\n", totalEven);
        System.out.printf("Tong cac so le la: %d", totalOdd);
    }
}
