package hw.hw_sanhar3;

public class OrderCalculator {
	public static void main(String[] args) {
		long price = 200000000L;
		int count = 18;
		int delivery = 3000;

		int discountPercent = 13;
		boolean isBigOrder;
		long total;

		long subtotal_undiscounted = (long) price * count; // (long) не обязателен, так как price уже является long
		// subtotal_undiscounted -> subtotalUndiscounted
		long subtotal = (long) subtotal_undiscounted * (100-discountPercent) / 100;
		// (long) не обязателен, так как subtotal_undiscounted уже является long
		long discount = subtotal_undiscounted - subtotal;
		System.out.println("Subtotal without discount: " + subtotal_undiscounted);
		System.out.println("Discount: " + discount);
		System.out.println("Subtotal: " + subtotal);

		total = subtotal + delivery;
		isBigOrder = total >= 2000; // нигде не используется, нужно вывести
		// также лучше сразу здесь объявить boolean isBigOrder и long total, нет смысла объявлять их выше отдельно
		System.out.println("Delivery: " + delivery);
		System.out.println("Total: " + total);
	}
}