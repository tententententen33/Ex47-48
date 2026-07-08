import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class NewRaceCondition47Demo {
	public static void main(String[] args) throws InterruptedException {
		SafeCounter47 counter = new SafeCounter47();

		ExecutorService es = Executors.newFixedThreadPool(4);
		for (int i = 0; i < 4; i++) {
			es.execute(() -> {
				for (int j = 0; j < 10000; j++) {
					counter.increment();
				}
			});
		}

		es.shutdown();
		es.awaitTermination(1, TimeUnit.MINUTES);
		System.out.println("期待値: 40000");
		System.out.println("実際の値: " + counter.getValue());
	}
}