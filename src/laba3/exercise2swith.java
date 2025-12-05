package laba3;
import java.util.Scanner;

public class exercise2swith {

	public static void main(String[] args) {
		Scanner in = new Scanner (System.in);
		System.out.println("Введите день недели: ");
		String day = in.nextLine().trim().toLowerCase();
		
		int num;
		switch(day){
		case "понедельник": num = 1; break;
		case "вторник": num = 2; break;
		case "среда": num = 3; break;
		case "четверг": num = 4; break;
		case "пятница": num = 5; break;
		case "суббота": num = 6; break;
		case "воскресенье": num = 7; break;
		default: num = -1; break;	
		}
		
		if (num != -1) {
			System.out.printf("Порядковый номер дня: %d%n", num);
		}
		else {
			System.out.println("Такого дня не существует или допущена ошибка");
		}
		
		in.close();
	}

}
