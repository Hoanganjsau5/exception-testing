import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Validate;

public class NotnullTest {
    @Test
    public void testNotNullWithNonNullObject() {
        Assertions.assertDoesNotThrow(() -> Validate.notNull("hello", "message"));
    }

    @Test
    public void testNotNullWithNullObject() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "The validated object is null");
        });
        Assertions.assertEquals("The validated object is null", exception.getMessage());
    }

    @Test
    public void testNotNullWithNullObjectAndFormattedMessage() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "The value must not be %s", "null");
        });
        Assertions.assertEquals("The value must not be null", exception.getMessage());
    }

    @Test
    public void testNotNullWithNullObjectAndMultipleValues() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            Validate.notNull(null, "Error: %s %s %d", "first", "second", 3);
        });
        Assertions.assertEquals("Error: first second 3", exception.getMessage());
    }
}