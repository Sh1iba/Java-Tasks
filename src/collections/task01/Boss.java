package collections.task01;

import java.util.Deque;

public class Boss {
    private final Deque<String> tasks;

    public Boss(Deque<String> tasks) {
        this.tasks = tasks;
    }

    public void giveTask(String task) {
        tasks.offerFirst(task);
        System.out.println("Дал задачу " + task);
    }
}
