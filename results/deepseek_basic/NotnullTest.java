import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Validate;

public class NotnullTest {
    @Test
    public void testNotNullWithNonNullObject() {
        String result = Validate.notNull("hello", "Message: %s", "test");
        Assertions.assertEquals("hello", result);
    }

    @Test
    public void testNotNullWithNullObject() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "The value must not be null: %s", "test");
        });
        Assertions.assertEquals("The value must not be null: test", exception.getMessage());
    }

    @Test
    public void testNotNullWithNullObjectAndNoValues() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "Object is null");
        });
        Assertions.assertEquals("Object is null", exception.getMessage());
    }

    @Test
    public void testNotNullWithMultipleValues() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "Error: %s %d %s", "first", 2, "third");
        });
        Assertions.assertEquals("Error: first 2 third", exception.getMessage());
    }

    @Test
    public void testNotNullReturnsObject() {
        Integer value = 42;
        Integer result = Validate.notNull(value, "Should not throw");
        Assertions.assertSame(value, result);
    }
}