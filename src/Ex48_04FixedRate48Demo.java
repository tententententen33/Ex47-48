import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex48_04FixedRate48Demo {
	public static void main(String[] args) throws InterruptedException {
		try (ScheduledExecutorService sche 
				= Executors.newScheduledThreadPool(1)) {
			sche.scheduleAtFixedRate(() -> {
				System.out.println("開始: " + LocalTime.now());
				try {
					Thread.sleep(1500);
				}catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
				System.out.println("終了: " + LocalTime.now());
			}, 0, 2, TimeUnit.SECONDS);
			
			Thread.sleep(7000);
		}
	}
}
