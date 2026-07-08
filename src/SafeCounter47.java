public class SafeCounter47 {
	private int value;

	public synchronized void increment() {
		value++;
	}

	public int getValue() {
		return value;
	}
}