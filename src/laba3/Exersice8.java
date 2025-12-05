package laba3;
import java.util.Arrays;

public class Exersice8 {

	public static void main(String[] args) {
        int size = 10;
        char[] arr = new char[size];
        String vowels = "AEIOU";
        
        char ch = 'A';
        int idx = 0;
        while (idx < size && ch <= 'Z') {
            if (vowels.indexOf(ch) == -1) { 
                arr[idx++] = ch;
            }
            ch++;
        }

        if (idx < size) {
            System.out.println("Недостаточно согласных в алфавите для заполнения массива.");
        } else {
            
            System.out.println(Arrays.toString(arr)); 
            
            for (char c : arr) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}