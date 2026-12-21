import java.util.Scanner;

public class MemberRegistration {
	static Scanner sc = new Scanner(System.in);

	public static void register() {
		while (true) {
			System.out.print("年齢を入力してください：");
			int age = sc.nextInt();
			System.out.println();
			try {
				AgeChecker.checkAge(age);

				if (age < 15 || age > 120) {
					throw new IllegalArgumentException();
				} else {
					System.out.println("会員登録が完了しました");
					break;
				}
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
				System.out.println("年齢を再入力してください");
				System.out.println("==============");
			}
		}
	}
}
