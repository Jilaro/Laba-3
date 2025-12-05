package laba3;
import java.util.Scanner;

public class Exersice5While {
	public static void main(String[] args) {
       
        Scanner in = new Scanner(System.in);
        System.out.print("Введите количество чисел: ");
        
        int count = in.nextInt();
        long sum = 0;
        int currentNumber = 0;
        int numbersAdded = 0;

        System.out.println("Числа, которые суммируются:");
        while (numbersAdded < count) {
            if (currentNumber % 5 == 2 || currentNumber % 3 == 1) {
                System.out.print(currentNumber + " ");
                sum += currentNumber;
                numbersAdded++;
            }
            currentNumber++;
        }

        System.out.println("\nСумма чисел: " + sum);
        in.close();
    }
}
