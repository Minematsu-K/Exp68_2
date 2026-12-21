import java.util.Scanner;

public class Exp68_1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("===映画館へようこそ===");
		System.out.println("1：チケット購入");
		System.out.println("2：会員登録");
		
		System.out.print("メニューを選択してください：");
		int select=sc.nextInt();
		System.out.println();
		
		if(select==1) {
			SaleTicket.buyTicket();
		}else if(select==2) {
			MemberRegistration.register();
		}else {
			System.out.println("メニュー番号が不正です");
		}
	}

}
