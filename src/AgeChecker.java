
public class AgeChecker {
	public static void checkAge(int age) throws IllegalArgumentException{
		if(age<15 ||age<120) {
			throw new IllegalArgumentException("年齢が不正です");
		}
	}
}
