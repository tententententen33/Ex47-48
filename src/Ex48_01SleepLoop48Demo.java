import java.time.LocalTime;

public class Ex48_01SleepLoop48Demo {
	public static void main(String[] args) throws InterruptedException {
		for(int i = 1; i <= 3; i++) {
			System.out.println(i + "回目: " + LocalTime.now());
			Thread.sleep(2000);
		}
		
		System.out.println("main:終了しました");
	}
}
