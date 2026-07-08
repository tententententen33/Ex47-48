import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex48_02ScheduleOnce48Demo {
	public static void main(String[] args) throws InterruptedException {
		try (ScheduledExecutorService sche = Executors.newScheduledThreadPool(1)) {

			System.out.println("main: 登録時刻 " + LocalTime.now());

			sche.schedule(() -> {
				System.out.println("task: 実行時刻 " + LocalTime.now());
			}, 3, TimeUnit.SECONDS);
			
//			System.out.println("main2");
//			上のメソッドは、3秒間待ってから実行されるからmain2が先に実行される。

			Thread.sleep(4000);
		}

		System.out.println("main: 終了しました");
	}
}