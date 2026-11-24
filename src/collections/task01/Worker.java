package collections.task01;

import java.util.Deque;

public class Worker {
    private final Deque<String> tasks;

    public Worker(Deque<String> tasks) {
        this.tasks = tasks;
    }

    public void takeTasks() {
        String task = tasks.pollFirst();
        if (task != null) {
            System.out.println("Выполняю задачу: " + task);
        } else {
            System.out.println("Нет работы! Можно идти домой");
        }
    }
}
