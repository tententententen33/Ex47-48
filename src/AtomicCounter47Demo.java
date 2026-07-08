import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter47Demo {
	private final AtomicInteger value = new AtomicInteger();

	public void increment() {
		value.incrementAndGet();
	}

	public int getValue() {
		return value.get();
	}
}
