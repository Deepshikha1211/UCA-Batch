package UnsolvedSA.algos;

import UnsolvedSA.model.Task;
import java.util.*;

public class SRTFScheduler implements Scheduler {

    @Override
    public void execute(List<Task> taskList) throws InterruptedException {
        // Sort by arrival time first
        taskList.sort(Comparator.comparingInt(Task::getArrivalTime));

        // Priority queue: first by remaining time, then by priority (lower = higher priority)
        PriorityQueue<Task> pq = new PriorityQueue<>((t1, t2) -> {
            if (t1.getRemainingTime() != t2.getRemainingTime()) {
                return Integer.compare(t1.getRemainingTime(), t2.getRemainingTime());
            }
            return Integer.compare(t1.getPriority(), t2.getPriority());
        });

        // Map of task to its thread
        Map<Task, Thread> taskThreadMap = new HashMap<>();

        // Start all threads paused
        for (Task t : taskList) {
            Thread thread = new Thread(t);
            thread.start();
            taskThreadMap.put(t, thread);
        }

        int currentTime = 0;
        int idx = 0;
        int completed = 0;

        while (completed < taskList.size()) {

            // Add tasks that have arrived by current time
            while (idx < taskList.size() && taskList.get(idx).getArrivalTime() <= currentTime) {
                pq.offer(taskList.get(idx));
                idx++;
            }

            if (pq.isEmpty()) {
                currentTime++;
                Thread.sleep(100);
                continue;
            }

            // Pick task with shortest remaining time (priority tie-break)
            Task currentTask = pq.poll();

            // Resume for 1 time unit
            currentTask.resume();
            Thread.sleep(100);
            currentTime++;

            // If task is completed
            if (currentTask.isCompleted()) {
                currentTask.calculateTimes(currentTime);
                completed++;
                System.out.printf("Task %d completed at time %d\n", currentTask.getTaskId(), currentTime);
            } else {
                pq.offer(currentTask); // put back into queue
            }
        }

        // Join all threads
        for (Thread t : taskThreadMap.values()) {
            t.join();
        }

        printStatistics(taskList);
    }

    private void printStatistics(List<Task> taskList) {
        System.out.println("\nTask | Completion | Turnaround | Waiting");
        for (Task t : taskList) {
            System.out.printf(" %2d  |     %2d     |     %2d     |    %2d\n",
                    t.getTaskId(), t.getCompletionTime(),
                    t.getTurnaroundTime(), t.getWaitingTime());
        }
    }
}
