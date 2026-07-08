import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Review44To46 {
	public static void main(String[] args) {
		Runnable task = () -> {
			System.out.println(Thread.currentThread().getName() + " が実行");
		};
		try (ExecutorService es = Executors.newFixedThreadPool(2)) {
			es.execute(task);
			es.execute(task);
		}
		
		System.out.println("mainスレッドの処理が終わりました");
	}
}
