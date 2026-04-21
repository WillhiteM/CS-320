package task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    public void testValidTaskCreation() {
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        assertEquals("2001", task.getTaskId());
        assertEquals("Homework", task.getName());
        assertEquals("Complete Java assignment", task.getDescription());
    }

    @Test
    public void testTaskIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Homework", "Complete Java assignment");
        });
    }

    @Test
    public void testTaskIdCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Homework", "Complete Java assignment");
        });
    }

    @Test
    public void testNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("2001", null, "Complete Java assignment");
        });
    }

    @Test
    public void testNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("2001", "ThisTaskNameIsWayTooLong", "Complete Java assignment");
        });
    }

    @Test
    public void testDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("2001", "Homework", null);
        });
    }

    @Test
    public void testDescriptionCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("2001", "Homework",
                "This description is definitely far too long to be accepted by the task object");
        });
    }

    @Test
    public void testUpdateName() {
        Task task = new Task("2001", "Homework", "Complete Java assignment");
        task.setName("Project");
        assertEquals("Project", task.getName());
    }

    @Test
    public void testUpdateDescription() {
        Task task = new Task("2001", "Homework", "Complete Java assignment");
        task.setDescription("Finish milestone four");
        assertEquals("Finish milestone four", task.getDescription());
    }
    
    @Test
    public void testSetNameInvalid() {
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setName(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setName("ThisNameIsWayTooLongToBeValid");
        });
    }

    @Test
    public void testSetDescriptionInvalid() {
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription("This description is definitely way too long to be accepted by the system and should fail validation");
        });
    }
    
    @Test
    public void testNameAtMaxLength() {
        Task task = new Task("2001", "12345678901234567890", "Complete Java assignment");
        assertEquals("12345678901234567890", task.getName());
    }

    @Test
    public void testDescriptionAtMaxLength() {
        Task task = new Task("2001", "Homework", "12345678901234567890123456789012345678901234567890");
        assertEquals("12345678901234567890123456789012345678901234567890", task.getDescription());
    }
}