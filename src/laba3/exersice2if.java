package laba3;

import java.util.Scanner;

public class exersice2if {

	public static void main(String[] args) {
		Scanner in = new Scanner (System.in);
		System.out.println("Введите день недели: ");
		String day = in.nextLine().trim().toLowerCase();
		
		int num;
		if(day.equals("понедельник")) num = 1;
		else if (day.equals("вторник")) num = 2;
		else if (day.equals("среда")) num = 3;
		else if (day.equals("четверг")) num = 4;
		else if (day.equals("пятница")) num = 5;
		else if (day.equals("суббота")) num = 6;
		else if (day.equals("воскресенье")) num = 7;
		else num = -1;
		
		if(num != -1) {
			System.out.printf("Порядковый номер дня: %d%n", num);
		}
		else {
			System.out.println("Такого дня не существует или допущена ошибка");
		}
		
		in.close();

	}

}
