package laba3;
import java.util.Scanner;

public class Exersice4While {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		System.out.print("Введите два целых числа: ");
		int a = in.nextInt();
		int b = in.nextInt();

		int from = Math.min(a, b);
		int to = Math.max(a, b);

		int i = from;
		while (i <= to) {
		if (i == from) System.out.print(i);
		else System.out.print(" " + i);
		i++;
		}
		System.out.println();

		in.close();

	}	

}
