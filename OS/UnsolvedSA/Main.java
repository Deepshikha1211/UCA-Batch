
package UnsolvedSA;
import UnsolvedSA.algos.RoundRobinScheduler;
import UnsolvedSA.model.Task;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, 0, 5, 1));
        tasks.add(new Task(2, 1, 3, 2));
        tasks.add(new Task(3, 2, 8, 1));
        tasks.add(new Task(4, 3, 6, 3));

        RoundRobinScheduler scheduler = new RoundRobinScheduler(2);
        scheduler.execute(tasks);
    }
}
