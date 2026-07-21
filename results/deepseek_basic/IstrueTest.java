import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Validate;

public class IstrueTest {
    @Test
    public void testIsTrueWithTrueExpression() {
        Assertions.assertDoesNotThrow(() -> Validate.isTrue(true, "Message"));
    }

    @Test
    public void testIsTrueWithFalseExpression() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class,
            () -> Validate.isTrue(false, "Error: %s", "test"));
        Assertions.assertEquals("Error: test", exception.getMessage());
    }

    @Test
    public void testIsTrueWithFalseExpressionAndNoArgs() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class,
            () -> Validate.isTrue(false, "Simple error"));
        Assertions.assertEquals("Simple error", exception.getMessage());
    }

    @Test
    public void testIsTrueWithFalseExpressionAndMultipleArgs() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class,
            () -> Validate.isTrue(false, "Values: %d, %s, %b", 42, "hello", true));
        Assertions.assertEquals("Values: 42, hello, true", exception.getMessage());
    }

    @Test
    public void testIsTrueWithNullMessage() {
        Assertions.assertThrows(IllegalArgumentException.class,
            () -> Validate.isTrue(false, null));
    }

    @Test
    public void testIsTrueWithNullValues() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class,
            () -> Validate.isTrue(false, "Error: %s", (Object[]) null));
        Assertions.assertEquals("Error: null", exception.getMessage());
    }
}