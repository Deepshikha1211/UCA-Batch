package UnsolvedSA.algos;

import UnsolvedSA.model.Task;
import java.util.*;

public class FCFSScheduler implements Scheduler {

    @Override
    public void execute(List<Task> taskList) throws InterruptedException {
        // Sort tasks by arrival time
        taskList.sort(Comparator.comparingInt(Task::getArrivalTime));

        Map<Task, Thread> taskThreadMap = new HashMap<>();

        // Start all task threads
        for (Task t : taskList) {
            Thread thread = new Thread(t);
            thread.start();
            taskThreadMap.put(t, thread);
        }

        int currentTime = 0;
        int idx = 0;
        int completed = 0;

        // Ready queue for tasks that have arrived
        Queue<Task> queue = new LinkedList<>();

        while (completed < taskList.size()) {

            // Add tasks that have arrived by current time
            while (idx < taskList.size() && taskList.get(idx).getArrivalTime() <= currentTime) {
                queue.offer(taskList.get(idx));
                idx++;
            }

            if (queue.isEmpty()) {
                currentTime++;
                Thread.sleep(100);
                continue;
            }

            // Pick the first arrived task (no preemption)
            Task currentTask = queue.poll();

            while (!currentTask.isCompleted()) {
                currentTask.resume(); // Execute one unit
                Thread.sleep(100);
                currentTime++;
            }

            // Task completed
            currentTask.calculateTimes(currentTime);
            completed++;
            System.out.printf("Task %d completed at time %d\n", currentTask.getTaskId(), currentTime);
        }

        // Wait for all threads to finish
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
