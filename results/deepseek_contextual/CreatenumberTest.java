import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.NumberUtils;

public class CreatenumberTest {
    
    @Test
    public void testCreateNumberWithValidInteger() {
        Number result = NumberUtils.createNumber("123");
        Assertions.assertEquals(123, result);
        Assertions.assertTrue(result instanceof Integer);
    }
    
    @Test
    public void testCreateNumberWithNull() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            NumberUtils.createNumber(null);
        });
    }
    
    @Test
    public void testCreateNumberWithEmptyString() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            NumberUtils.createNumber("");
        });
    }
    
    @Test
    public void testCreateNumberWithLong() {
        Number result = NumberUtils.createNumber("1234567890123");
        Assertions.assertTrue(result instanceof Long);
        Assertions.assertEquals(1234567890123L, result);
    }
    
    @Test
    public void testCreateNumberWithFloat() {
        Number result = NumberUtils.createNumber("123.45");
        Assertions.assertTrue(result instanceof Float || result instanceof Double);
    }
    
    @Test
    public void testCreateNumberWithHex() {
        Number result = NumberUtils.createNumber("0xFF");
        Assertions.assertEquals(255, result.intValue());
    }
}