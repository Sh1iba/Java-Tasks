package collections.task01;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        Boss boss = new Boss(deque);
        Worker worker = new Worker(deque);
        for(int i = 1; i <= 5; i++) {
            boss.giveTask(": " + i);
        }
        for(int i = 0; i <= 5; i++) {
            worker.takeTasks();
        }

    }
}
