package questions;

import java.util.*;

class Message {
    public String msg;
    public int timeStamp;
    boolean shouldPrintMessage;

    public Message(String msg, int timeStamp) {
        this.msg = msg;
        this.timeStamp = timeStamp;
        this.shouldPrintMessage = true;
    }

    public String toString() {
        return msg + " " + timeStamp + " " + shouldPrintMessage;
    }
}

class RobotTracker2 {
    private Map<String, Message> messageTimeStamp;
    private Queue<Message> queue;

    public RobotTracker2() {
        this.messageTimeStamp = new HashMap<>();
        this.queue = new LinkedList<>();
    }

    public void shouldPrintMessage(Message message) {
        if (message == null || message.msg == null) return;

        if (messageTimeStamp.containsKey(message.msg)) {
            Message olderMessage = messageTimeStamp.get(message.msg);
            if (olderMessage.timeStamp - message.timeStamp < 10) {
                // Conflict within 10 time units → mark both false
                olderMessage.shouldPrintMessage = false;
                message.shouldPrintMessage = false;
            }
        }

        queue.offer(message);
        messageTimeStamp.put(message.msg, message);

        // Print messages safe to print (timestamp <= current - 10)
        printTillThisTimeStamp(message.timeStamp - 10);
    }

    private void printTillThisTimeStamp(int thresholdTime) {
        while (!queue.isEmpty() && queue.peek().timeStamp <= thresholdTime) {
            Message message = queue.poll();
            if (message.shouldPrintMessage) {
                System.out.println("[" + message.timeStamp + ", \"" + message.msg + "\"]");
            }
        }
    }

    public static void main(String[] args) {
        RobotTracker2 robotTracker = new RobotTracker2();

        robotTracker.shouldPrintMessage(new Message("hello", 1)); 
        robotTracker.shouldPrintMessage(new Message("hello", 3));
        robotTracker.shouldPrintMessage(new Message("bye", 8)); 
        robotTracker.shouldPrintMessage(new Message("yoo", 10)); // print this
        robotTracker.shouldPrintMessage(new Message("hello", 12)); 
        robotTracker.shouldPrintMessage(new Message("bye", 13));
        robotTracker.shouldPrintMessage(new Message("bye", 24));
        
        // Print remaining messages that are safe after last message processed
        robotTracker.printTillThisTimeStamp(Integer.MAX_VALUE);
    }
}
