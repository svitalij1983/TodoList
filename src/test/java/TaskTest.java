import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    public void testSimpleTaskMatchesSuccess(){

        Task task = new SimpleTask(345, "Позвонить родителям");
        boolean actual = task.matches("Позвонить");
        Assertions.assertTrue(actual);
    }

    @Test
    public void testSimpleTaskMatchesFailed(){

        Task task = new SimpleTask(345, "Позвонить родителям");
        boolean actual = task.matches("Создать");
        Assertions.assertFalse(actual);
    }

}