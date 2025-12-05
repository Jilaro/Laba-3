package laba3;
import java.util.Scanner;

public class Exersice4For {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		System.out.print("Введите два целых числа: ");
		int a = in.nextInt();
		int b = in.nextInt();

		int from = Math.min(a, b);
		int to = Math.max(a, b);

		for (int i = from; i <= to; i++) {
		if (i == from) System.out.print(i);
		else System.out.print(" " + i);
		}
		System.out.println();

		in.close();
		
	}

}
