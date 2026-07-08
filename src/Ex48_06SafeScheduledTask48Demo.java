import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex48_06SafeScheduledTask48Demo {
	public static void main(String[] args) throws InterruptedException {
		try (ScheduledExecutorService sche = Executors.newScheduledThreadPool(1)) {

			sche.scheduleAtFixedRate(() -> {
				try {
					System.out.println("定期処理: " + LocalTime.now());
					// ここに監視や保存などの処理を書く 
				} catch (Exception e) {
					System.out.println("タスク内でエラーを受け止めました");
					e.printStackTrace();
				}
			}, 0, 2, TimeUnit.SECONDS);

			Thread.sleep(7000);
		}
	}
}