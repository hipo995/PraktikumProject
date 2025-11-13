package org.mavensample;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ToDoListTest {

    @Test
    public void testAddAndGetTask() {
        ToDoList list = new ToDoList();
        int id = list.addTask("Learn JUnit");
        Task task = list.getTask(id);

        assertEquals("Learn JUnit", task.getDescription());
        assertFalse(task.isCompleted());
        assertEquals(id, task.getId());
    }

    @Test
    public void testGetTaskThrowsIfNotFound() {
        ToDoList list = new ToDoList();
        assertThrows(NoSuchElementException.class, () -> list.getTask(999));
    }

    @Test
    public void testRemoveTask() {
        ToDoList list = new ToDoList();
        int id = list.addTask("Remove me");

        list.removeTask(id);
        assertThrows(NoSuchElementException.class, () -> list.getTask(id));
    }

    @Test
    public void testGetPendingAndCompletedTasks() {
        ToDoList list = new ToDoList();
        int id1 = list.addTask("Do A");
        int id2 = list.addTask("Do B");

        // Mark one as completed
        list.getTask(id1).markCompleted();

        List<Task> pending = list.getPendingTasks();
        List<Task> completed = list.getCompletedTasks();

        assertEquals(1, pending.size());
        assertEquals("Do B", pending.get(0).getDescription());

        assertEquals(1, completed.size());
        assertEquals("Do A", completed.get(0).getDescription());
    }

    @Test
    public void testGetAllTasksAndCount() {
        ToDoList list = new ToDoList();
        list.addTask("Task 1");
        list.addTask("Task 2");

        assertEquals(2, list.getTaskCount());
        assertEquals(2, list.getAllTasks().size());
    }

    @Test
    public void testClearAll() {
        ToDoList list = new ToDoList();
        list.addTask("Task 1");
        list.addTask("Task 2");

        list.clearAll();

        assertEquals(0, list.getTaskCount());
        assertTrue(list.getAllTasks().isEmpty());
    }
}

