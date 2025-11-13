package org.mavensample;
import java.util.*;


/**
 * A todo list.
 */
public class ToDoList {
    /**
     * Map from task ID to task.
     */
    private final Map<Integer, Task> tasks = new LinkedHashMap<>();

    /**
     * Adds a task.
     * @param description description
     * @return ID of created task
     */
    public int addTask(String description) {
        Task t = new Task(description);
        tasks.put(t.getId(), t);
        return t.getId();
    }

    /**
     * Returns a task by ID.
     * @param id ID of task
     * @return task
     * @throws NoSuchElementException if task with ID does not exist
     */
    public Task getTask(int id) {
        if(!tasks.containsKey(id)) {
            throw new NoSuchElementException("No task with ID " + id + " exists.");
        }
        return tasks.get(id);
    }

    /**
     * Returns all tasks.
     * @return returns all tasks
     */
    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks.values()));
    }

    /**
     * Returns number of tasks.
     * @return number of tasks
     */
    public long getTaskCount() {
        return tasks.size();
    }

    /**
     * Returns list of pending (non-completed) tasks.
     * @return list of tasks
     */
    public List<Task> getPendingTasks() {
        List<Task> pending = new ArrayList<>();
        for (Task t : tasks.values()) {
            if (!t.isCompleted()) {
                pending.add(t);
            }
        }
        return pending;
    }

    /**
     * Returns list of completed tasks.
     * @return list of tasks
     */
    public List<Task> getCompletedTasks() {
        List<Task> done = new ArrayList<>();
        for (Task t : tasks.values()) {
            if (t.isCompleted()) {
                done.add(t);
            }
        }
        return done;
    }

    /**
     * Removes a task with given ID.
     * @param id ID of task
     * @throws NoSuchElementException if task does not exist
     */
    public void removeTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new NoSuchElementException("Keine Task mit ID " + id);
        }
        tasks.remove(id);
    }

    /**
     * Clears list of tasks.
     */
    public void clearAll() {
        tasks.clear();
    }
}


