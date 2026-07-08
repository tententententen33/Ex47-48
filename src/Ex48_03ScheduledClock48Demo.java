import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex48_03ScheduledClock48Demo {
	public static void main(String[] args) throws InterruptedException {
		try (ScheduledExecutorService sche = Executors.newScheduledThreadPool(2)) {

			sche.scheduleAtFixedRate(() -> {
				System.out.println("現在時刻: " + LocalTime.now()
						+ " / " + Thread.currentThread().getName());
			}, 0, 2, TimeUnit.SECONDS);

			Thread.sleep(7000);
		}

		System.out.println("main: スケジュール実行を終了しました");
	}
}