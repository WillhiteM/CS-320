package task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    @Test
    public void testAddTask() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);

        assertEquals(task, service.getTaskById("2001"));
    }

    @Test
    public void testAddDuplicateTaskIdFails() {
        TaskService service = new TaskService();
        Task task1 = new Task("2001", "Homework", "Complete Java assignment");
        Task task2 = new Task("2001", "Project", "Finish software testing project");

        service.addTask(task1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(task2);
        });
    }

    @Test
    public void testDeleteTask() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);
        service.deleteTask("2001");

        assertThrows(IllegalArgumentException.class, () -> {
            service.getTaskById("2001");
        });
    }

    @Test
    public void testDeleteNonexistentTaskFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("9999");
        });
    }

    @Test
    public void testUpdateName() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);
        service.updateName("2001", "Project");

        assertEquals("Project", service.getTaskById("2001").getName());
    }

    @Test
    public void testUpdateDescription() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);
        service.updateDescription("2001", "Finish milestone four");

        assertEquals("Finish milestone four", service.getTaskById("2001").getDescription());
    }

    @Test
    public void testUpdateNonexistentTaskFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateName("9999", "Project");
        });
    }
    
    @Test
    public void testUpdateNameInvalid() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateName("2001", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateName("2001", "ThisNameIsWayTooLongToBeValid");
        });
    }

    @Test
    public void testUpdateDescriptionInvalid() {
        TaskService service = new TaskService();
        Task task = new Task("2001", "Homework", "Complete Java assignment");

        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateDescription("2001", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateDescription("2001", "This description is definitely way too long to be accepted by the system and should fail validation");
        });
    }
    
    @Test
    public void testAddNullTaskFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(null);
        });
    }
}