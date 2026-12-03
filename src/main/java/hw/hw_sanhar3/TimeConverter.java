package hw.hw_sanhar3;

public class TimeConverter {
	public static void main(String[] args) {
		int totalSeconds = 1199+3700;
		int hours = totalSeconds / 3600;
		int minutes = (totalSeconds - hours * 3600) / 60;
		int seconds = totalSeconds % 60;

		System.out.printf("%d seconds is %02d:%02d:%02d\n", totalSeconds, hours, minutes, seconds);
	}
}