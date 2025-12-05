package laba3;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Exersice10 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int size = sc.nextInt();
        if (size <= 0) {
            System.out.println("Некорректный размер массива");
            sc.close();
            return;
        }

        int[] arr = new int[size];
        Random rnd = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(1000); 
        }

        System.out.println("До сортировки: " + Arrays.toString(arr));

        Arrays.sort(arr);
        for (int i = 0; i < size / 2; i++) {
            int tmp = arr[i];
            arr[i] = arr[size - 1 - i];
            arr[size - 1 - i] = tmp;
        }

        System.out.println("После сортировки по убыванию: " + Arrays.toString(arr));
        sc.close();
    }
}