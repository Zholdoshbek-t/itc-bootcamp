package hw.hw_sanhar3;

public class AccessRule {
	public static void main(String[] args) {
		int age = 21;
		boolean verified = true;
		boolean blocked = false;
		boolean admin = true;
		boolean canEnter = (age >= 18 && verified && !blocked) || (admin);
	}
}