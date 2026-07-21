import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.NumberUtils;
import java.math.BigDecimal;
import java.math.BigInteger;

public class CreatenumberTest {

    @Test
    public void testCreateNumberInteger() {
        Number result = NumberUtils.createNumber("123");
        Assertions.assertEquals(Integer.valueOf(123), result);
        Assertions.assertTrue(result instanceof Integer);
    }

    @Test
    public void testCreateNumberLong() {
        Number result = NumberUtils.createNumber("1234567890123");
        Assertions.assertEquals(Long.valueOf(1234567890123L), result);
        Assertions.assertTrue(result instanceof Long);
    }

    @Test
    public void testCreateNumberFloat() {
        Number result = NumberUtils.createNumber("3.14f");
        Assertions.assertEquals(Float.valueOf(3.14f), result);
        Assertions.assertTrue(result instanceof Float);
    }

    @Test
    public void testCreateNumberDouble() {
        Number result = NumberUtils.createNumber("2.71828d");
        Assertions.assertEquals(Double.valueOf(2.71828d), result);
        Assertions.assertTrue(result instanceof Double);
    }

    @Test
    public void testCreateNumberBigDecimal() {
        Number result = NumberUtils.createNumber("123.456");
        Assertions.assertEquals(new BigDecimal("123.456"), result);
        Assertions.assertTrue(result instanceof BigDecimal);
    }

    @Test
    public void testCreateNumberBigInteger() {
        Number result = NumberUtils.createNumber("999999999999999999999999999999");
        Assertions.assertEquals(new BigInteger("999999999999999999999999999999"), result);
        Assertions.assertTrue(result instanceof BigInteger);
    }

    @Test
    public void testCreateNumberHex() {
        Number result = NumberUtils.createNumber("0xFF");
        Assertions.assertEquals(Integer.valueOf(255), result);
    }

    @Test
    public void testCreateNumberNegative() {
        Number result = NumberUtils.createNumber("-42");
        Assertions.assertEquals(Integer.valueOf(-42), result);
    }

    @Test
    public void testCreateNumberNullThrowsException() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            NumberUtils.createNumber(null);
        });
    }

    @Test
    public void testCreateNumberEmptyStringThrowsException() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            NumberUtils.createNumber("");
        });
    }

    @Test
    public void testCreateNumberInvalidStringThrowsException() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            NumberUtils.createNumber("abc");
        });
    }

    @Test
    public void testCreateNumberLeadingZeros() {
        Number result = NumberUtils.createNumber("007");
        Assertions.assertEquals(Integer.valueOf(7), result);
    }

    @Test
    public void testCreateNumberWithPlusSign() {
        Number result = NumberUtils.createNumber("+123");
        Assertions.assertEquals(Integer.valueOf(123), result);
    }
}