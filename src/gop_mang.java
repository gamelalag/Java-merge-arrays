import java.util.Arrays;
import java.util.Scanner;

public class gop_mang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1;
        do {
            System.out.print("Nhập số phần tử mảng 1: ");
            n1 = scanner.nextInt();
            if (n1 > 20 || n1 < 0) System.out.println("Nhap lai");
        } while (n1 > 20 || n1 < 0);

        int[] array = new int[n1];
        for (int i = 0; i < n1; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }
        int n2;
        do {
            System.out.print("Nhập số phần tử mảng 2: ");
            n2 = scanner.nextInt();
            if (n2 > 20 || n2 < 0) System.out.println("Nhap lai");
        } while (n2 > 20 || n2 < 0);

        int[] array1 = new int[n2];
        for (int i = 0; i < n2; i++) { // Sửa n1 thành n2 cho đúng vòng lặp
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            array1[i] = scanner.nextInt();
        }
        int[] array3 = new int[n1 + n2];
        for (int i = 0; i < array.length; i++) {
            array3[i] = array[i];
        }
        for (int i = 0; i < array1.length; i++) {
            array3[n1 + i] = array1[i];
        }
        System.out.println("\nMảng 1: " + Arrays.toString(array));
        System.out.println("Mảng 2: " + Arrays.toString(array1));
        System.out.println("Mảng sau khi gộp: " + Arrays.toString(array3));
    }
}