package laba3;
import java.util.Scanner;


public class Exersice5For {
	public static void main(String[] args) {
	       
		Scanner in = new Scanner(System.in);
        System.out.print("Введите количество чисел: ");
        
        int count = in.nextInt();
        long sum = 0;
        int currentNumber = 0;

        System.out.println("Числа, которые суммируются:");
        for (int i = 0; i < count; i++) {
            while (true) {
                if (currentNumber % 5 == 2 || currentNumber % 3 == 1) {
                    System.out.print(currentNumber + " ");
                    sum += currentNumber;
                    currentNumber++;
                    break;
                }
                currentNumber++;
            }
        }

        System.out.println("\nСумма чисел: " + sum);
        in.close();
	}

}
