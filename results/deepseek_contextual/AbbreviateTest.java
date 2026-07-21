import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.StringUtils;

public class AbbreviateTest {

    @Test
    public void testAbbreviateWithMaxWidthLessThan7ThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            StringUtils.abbreviate("hello world", 2, 6);
        });
    }

    @Test
    public void testAbbreviateWithOffsetAndMaxWidth() {
        String result = StringUtils.abbreviate("hello world", 2, 10);
        Assertions.assertEquals("...o w...", result);
    }

    @Test
    public void testAbbreviateNullStringReturnsNull() {
        String result = StringUtils.abbreviate(null, 0, 10);
        Assertions.assertNull(result);
    }

    @Test
    public void testAbbreviateEmptyStringReturnsEmptyString() {
        String result = StringUtils.abbreviate("", 0, 10);
        Assertions.assertEquals("", result);
    }

    @Test
    public void testAbbreviateStringShorterThanMaxWidth() {
        String result = StringUtils.abbreviate("hello", 0, 10);
        Assertions.assertEquals("hello", result);
    }

    @Test
    public void testAbbreviateStringEqualToMaxWidth() {
        String result = StringUtils.abbreviate("hello world", 0, 11);
        Assertions.assertEquals("hello world", result);
    }

    @Test
    public void testAbbreviateWithOffsetZero() {
        String result = StringUtils.abbreviate("hello world", 0, 8);
        Assertions.assertEquals("hello...", result);
    }

    @Test
    public void testAbbreviateWithOffsetGreaterThanStringLength() {
        String result = StringUtils.abbreviate("hello world", 20, 10);
        Assertions.assertEquals("...o w...", result);
    }

    @Test
    public void testAbbreviateWithNegativeOffset() {
        String result = StringUtils.abbreviate("hello world", -1, 10);
        Assertions.assertEquals("...o w...", result);
    }

    @Test
    public void testAbbreviateWithMaxWidthEqualTo7() {
        String result = StringUtils.abbreviate("hello world", 0, 7);
        Assertions.assertEquals("hello..", result);
    }

    @Test
    public void testAbbreviateWithOffsetAndMaxWidthExact() {
        String result = StringUtils.abbreviate("abcdefghijklmno", 5, 10);
        Assertions.assertEquals("...ef...", result);
    }
}