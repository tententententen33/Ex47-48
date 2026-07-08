import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors; 
 
public class AtomicCounter47 { 
    public static void main(String[] args) { 
        AtomicCounter47Demo counter = new AtomicCounter47Demo(); 
 
        int taskCount = 4; 
        int loopCount = 10000; 
 
        try (ExecutorService es = Executors.newFixedThreadPool(4)) { 
            for (int i = 0; i < taskCount; i++) { 
                es.execute(() -> { 
                    for (int j = 0; j < loopCount; j++) { 
                        counter.increment(); 
                    } 
                }); 
            } 
        } 
 
        System.out.println("期待する値: " + (taskCount * loopCount)); 
        System.out.println("実際の値: " + counter.getValue()); 
    } 
} 