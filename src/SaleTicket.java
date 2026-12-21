import java.util.Scanner;

public class SaleTicket {
	static Scanner sc=new Scanner(System.in);

	public static void buyTicket() {
		try {
			
			System.out.print("年齢を入力してください：");
			int age=sc.nextInt();
			System.out.println();
			
			AgeChecker.checkAge(age);
			
			if(age<15 ||age>120) {
				throw new IllegalArgumentException();
			}else {
				System.out.println("チケットを購入しました");
			}
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

}