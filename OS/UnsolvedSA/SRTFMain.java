package UnsolvedSA;

import UnsolvedSA.algos.SRTFScheduler;
import UnsolvedSA.model.Task;
import java.util.*;

public class SRTFMain {
    public static void main(String[] args) throws InterruptedException {
        List<Task> tasks = new ArrayList<>();

        // Task(taskId, arrivalTime, burstTime, priority)
        tasks.add(new Task(1, 0, 5, 1));  // arrives at 0, needs 5 units
        tasks.add(new Task(2, 1, 3, 2));  // arrives at 1, needs 3 units
        tasks.add(new Task(3, 2, 8, 1));  // arrives at 2, needs 8 units
        tasks.add(new Task(4, 3, 6, 3));  // arrives at 3, needs 6 units

        // No quantum needed for SRTF
        SRTFScheduler scheduler = new SRTFScheduler();
        scheduler.execute(tasks);
    }
}


