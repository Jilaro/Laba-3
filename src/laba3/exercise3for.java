package laba3;

import java.util.Scanner;

public class exercise3for {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Введите количество цифр: ");
		int num = in.nextInt();
		
		if (num <= 0) {
			System.out.println("число должно быть больше ноля");
			in.close();
			return;
		}
		
		long a = 1, b = 1;
		
		for (int i = 1; i <= num; i++) {
			if (i == 1) System.out.print(a);
			else System.out.print(" " + a);

			long next = a + b;
			a = b;
			b = next;
			}
			System.out.println();
		
		in.close();
	}

}
