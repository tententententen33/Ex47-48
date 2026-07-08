import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Ex48_09VirtualThreadSleep48Demo {
	public static void main(String[] args) {
		try (ExecutorService es = Executors.newVirtualThreadPerTaskExecutor()) {

			IntStream.rangeClosed(1, 10).forEach(i -> {
				es.execute(() -> {
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
					}
					System.out.println("終了: task-" + i);
				});
			});
		}

		System.out.println("main: すべて登録し、終了を待ちました");
	}
}