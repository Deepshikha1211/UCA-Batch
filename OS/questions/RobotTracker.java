package questions;

import java.util.HashMap;
import java.util.Map;

class Message {
    public String msg;
    public int timeStamp;

    public Message(String msg, int timeStamp) {
        this.msg = msg;
        this.timeStamp = timeStamp;
    }
}

interface MessageTracker {
    Message getMessage();
}

class RobotTracker {
    MessageTracker messageTracker;
    private Map<String, Integer> lastPrintedTimeMap = new HashMap<>();

    public RobotTracker(MessageTracker messageTracker) {
        this.messageTracker = messageTracker;
    }

    public void pollMessage() {
        while (true) {
            Message message = messageTracker.getMessage();
            shouldPrintMessage(message);
        }
    }

    public void shouldPrintMessage(Message message) {
        if (message == null || message.msg == null) return;

        int timestamp = message.timeStamp;
        String msg = message.msg;

        if (!lastPrintedTimeMap.containsKey(msg)) {
            // Message not printed before - print and record time
            printMessage(message);
            lastPrintedTimeMap.put(msg, timestamp);
        } else {
            int lastTime = lastPrintedTimeMap.get(msg);
            if (timestamp - lastTime >= 10) {
                // Enough time passed - print and update time
                printMessage(message);
                lastPrintedTimeMap.put(msg, timestamp);
            }
            // else do not print (skip)
        }
    }

    private void printMessage(Message message) {
        System.out.println("[" + message.timeStamp + ", \"" + message.msg + "\"]");
    }

    public static void main(String[] args) {
        RobotTracker robotTracker = new RobotTracker(null);
        robotTracker.shouldPrintMessage(new Message("hello", 1));  // print
        robotTracker.shouldPrintMessage(new Message("hello", 2));  // skip
        robotTracker.shouldPrintMessage(new Message("bye", 8));    // print
        robotTracker.shouldPrintMessage(new Message("hello", 12)); // print
        robotTracker.shouldPrintMessage(new Message("bye", 13));   // skip
    }
}

