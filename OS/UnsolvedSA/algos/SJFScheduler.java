package UnsolvedSA.algos;

import UnsolvedSA.model.Task;
import java.util.*;

public class SJFScheduler implements Scheduler {

    @Override
    public void execute(List<Task> taskList) throws InterruptedException {
        // Sort initially by arrival time
        taskList.sort(Comparator.comparingInt(Task::getArrivalTime));

        PriorityQueue<Task> pq = new PriorityQueue<>( (t1, t2) -> {
        if (t1.getBurstTime() != t2.getBurstTime()) {
            return Integer.compare(t1.getBurstTime(), t2.getBurstTime()); // Shortest burst first
        } else if (t1.getPriority() != t2.getPriority()) {
            return Integer.compare(t1.getPriority(), t2.getPriority()); // Lower priority value first
        } else {
            return Integer.compare(t1.getArrivalTime(), t2.getArrivalTime()); // Earlier arrival first
        }
    }
);


        Map<Task, Thread> taskThreadMap = new HashMap<>();

        for (Task t : taskList) {
            Thread thread = new Thread(t);
            thread.start();
            taskThreadMap.put(t, thread);
        }

        int currentTime = 0;
        int idx = 0;
        int completed = 0;

        while (completed < taskList.size()) {
            // Add arrived tasks
            while (idx < taskList.size() && taskList.get(idx).getArrivalTime() <= currentTime) {
                pq.offer(taskList.get(idx));
                idx++;
            }

            if (pq.isEmpty()) {
                currentTime++;
                Thread.sleep(100);
                continue;
            }

            Task currentTask = pq.poll();

            // Run task till completion (non-preemptive)
            while (!currentTask.isCompleted()) {
                currentTask.resume();
                Thread.sleep(100);
                currentTime++;
            }

            currentTask.calculateTimes(currentTime);
            completed++;
            System.out.printf("Task %d completed at time %d\n", currentTask.getTaskId(), currentTime);
        }

        // Wait for threads to finish
        for (Thread t : taskThreadMap.values()) {
            t.join();
        }

        printStatistic(taskList);
    }

    private void printStatistic(List<Task> taskList) {
        System.out.println("\nTask | Completion | Turnaround | Waiting");
        for (Task t : taskList) {
            System.out.printf(" %2d  |     %2d     |     %2d     |    %2d\n",
                    t.getTaskId(), t.getCompletionTime(),
                    t.getTurnaroundTime(), t.getWaitingTime());
        }
    }
}
