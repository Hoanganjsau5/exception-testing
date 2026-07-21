import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.StringUtils;

public class AbbreviateTest {

    @Test
    public void testAbbreviateNullString() {
        Assertions.assertNull(StringUtils.abbreviate(null, 0, 10));
    }

    @Test
    public void testAbbreviateEmptyString() {
        Assertions.assertEquals("", StringUtils.abbreviate("", 0, 10));
    }

    @Test
    public void testAbbreviateMaxWidthLessThan4() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            StringUtils.abbreviate("Hello", 0, 3);
        });
    }

    @Test
    public void testAbbreviateStringShorterThanMaxWidth() {
        Assertions.assertEquals("Hello", StringUtils.abbreviate("Hello", 0, 10));
    }

    @Test
    public void testAbbreviateStringEqualToMaxWidth() {
        Assertions.assertEquals("Hello World", StringUtils.abbreviate("Hello World", 0, 11));
    }

    @Test
    public void testAbbreviateWithOffsetZero() {
        Assertions.assertEquals("Hello...", StringUtils.abbreviate("Hello World", 0, 8));
    }

    @Test
    public void testAbbreviateWithOffsetGreaterThanZero() {
        Assertions.assertEquals("...World", StringUtils.abbreviate("Hello World", 6, 8));
    }

    @Test
    public void testAbbreviateWithOffsetInMiddle() {
        Assertions.assertEquals("...o Wor...", StringUtils.abbreviate("Hello World", 4, 10));
    }

    @Test
    public void testAbbreviateWithOffsetGreaterThanStringLength() {
        Assertions.assertEquals("Hello World", StringUtils.abbreviate("Hello World", 20, 12));
    }

    @Test
    public void testAbbreviateWithNegativeOffset() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            StringUtils.abbreviate("Hello", -1, 10);
        });
    }

    @Test
    public void testAbbreviateMaxWidthEquals4() {
        Assertions.assertEquals("H...", StringUtils.abbreviate("Hello", 0, 4));
    }

    @Test
    public void testAbbreviateWithOffsetAndMaxWidth() {
        Assertions.assertEquals("...i...", StringUtils.abbreviate("abcdefghij", 8, 6));
    }
}