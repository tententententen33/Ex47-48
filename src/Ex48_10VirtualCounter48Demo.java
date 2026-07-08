import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Ex48_10VirtualCounter48Demo {
	public static void main(String[] args) {
		AtomicInteger count = new AtomicInteger();

		try (ExecutorService es = Executors.newVirtualThreadPerTaskExecutor()) {

			for (int i = 0; i < 100; i++) {
				es.execute(() -> {
					count.incrementAndGet();
				});
			}
		}

		System.out.println("処理件数: " + count.get());
	}
}