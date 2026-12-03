package hw.hw_sanhar3;

public class Access {
	public static void main(String[] args) {
		boolean hasTicket = false;
		boolean isBlocked = false;
		boolean isAdmin = true;

		boolean canEnter = (isAdmin) || (hasTicket && !isBlocked);
	}
}