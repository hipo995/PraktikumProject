package org.mavensample;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    public void testTaskCreationAndGetters() {
        Task task = new Task("Do something");
        assertEquals("Do something", task.getDescription());
        assertFalse(task.isCompleted());
        assertTrue(task.getId() > 0);
    }

    @Test
    public void testTaskCreationThrowsIfDescriptionInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Task(null));
        assertThrows(IllegalArgumentException.class, () -> new Task(""));
        assertThrows(IllegalArgumentException.class, () -> new Task("  "));
    }

    @Test
    public void testMarkCompletedChangesStatus() {
        Task task = new Task("Finish work");
        task.markCompleted();
        assertTrue(task.isCompleted());
    }

    @Test
    public void testMarkCompletedThrowsIfAlreadyCompleted() {
        Task task = new Task("Read book");
        task.markCompleted();
        assertThrows(IllegalStateException.class, () -> task.markCompleted());
    }
}





