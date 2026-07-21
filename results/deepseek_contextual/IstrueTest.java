import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Validate;

public class IstrueTest {
    @Test
    public void testIsTrueWithTrueExpression() {
        Assertions.assertDoesNotThrow(() -> Validate.isTrue(1 > 0, "message"));
    }

    @Test
    public void testIsTrueWithFalseExpression() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Validate.isTrue(1 < 0, "The value must be greater than zero: %d", 1);
        });
        Assertions.assertEquals("The value must be greater than zero: 1", exception.getMessage());
    }

    @Test
    public void testIsTrueWithFalseExpressionAndNoValues() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Validate.isTrue(false, "Custom error message");
        });
        Assertions.assertEquals("Custom error message", exception.getMessage());
    }

    @Test
    public void testIsTrueWithFalseExpressionAndMultipleValues() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Validate.isTrue(false, "Values: %s, %d, %f", "test", 42, 3.14);
        });
        Assertions.assertEquals("Values: test, 42, 3.140000", exception.getMessage());
    }

    @Test
    public void testIsTrueWithNullMessage() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Validate.isTrue(false, null);
        });
    }
}