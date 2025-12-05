package laba3;
import java.util.Scanner;


public class exercise1 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("введите число от 1-7: ");
		int num = in.nextInt();
		
		String day;
		switch (num){
		case 1: day = "Понедельник"; break;
		case 2: day = "Вторник"; break;
		case 3: day = "Среда"; break;
		case 4: day = "Четверг"; break;
		case 5: day = "Пятница"; break;
		case 6: day = "Суббота"; break;
		case 7: day = "Воскресенье"; break;
		default: day = null; break;
		}
		
		if (day != null) {
			System.out.printf("День недели: %s%n", day);
			} 
		else {
			System.out.println("Некорректное значение: нужно число от 1 до 7");
			}
		
		in.close();
	}
}
