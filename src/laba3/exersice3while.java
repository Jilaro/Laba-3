package laba3;
import java.util.Scanner;

public class exersice3while {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Какое кол-во чисел в последовательности хотите получить: ");
		int num = in.nextInt();
		
		if (num <= 0) {
			System.out.println("число должно быть больше ноля");
			in.close();
			return;
		}
		
		long a = 1, b = 1;
		int i = 0;
		
		while (i < num) {
			if (i == 0) System.out.print(a);
			else System.out.print(" " + a);

			long next = a + b;
			a = b;
			b = next;
			i++;
			}
		
			System.out.println();
	}

}
