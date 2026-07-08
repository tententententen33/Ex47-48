import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Ex48_07CancelSchedule48Demo {
	public static void main(String[] args) throws InterruptedException {
		try (ScheduledExecutorService sche = Executors.newScheduledThreadPool(1)) {

			ScheduledFuture<?> future = sche.scheduleAtFixedRate(() -> {
				System.out.println("実行中: " + LocalTime.now());
			}, 0, 1, TimeUnit.SECONDS);

			Thread.sleep(3500);
			future.cancel(false);
			System.out.println("main: 定期実行をキャンセルしました");

			Thread.sleep(1500);
		}
	}
}