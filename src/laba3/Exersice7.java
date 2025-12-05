package laba3;

public class Exersice7 {

	public static void main(String[] args) {
        int size = 10; 
        char[] arr = new char[size];
        char start = 'а';

        for (int i = 0; i < size; i++) {
            arr[i] = (char) (start + i * 2);
        }

        System.out.println("Прямой порядок:");
        for (char c : arr) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.println("Обратный порядок:");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
