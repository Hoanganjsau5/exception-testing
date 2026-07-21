import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.text.StrBuilder;

public class SetlengthTest {
    @Test
    public void testSetLengthThrowsExceptionForNegativeLength() {
        StrBuilder sb = new StrBuilder("hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.setLength(-1);
        });
    }

    @Test
    public void testSetLengthExtendsLengthWithNullCharacters() {
        StrBuilder sb = new StrBuilder("hello");
        sb.setLength(10);
        Assertions.assertEquals(10, sb.length());
        Assertions.assertEquals("hello     ", sb.toString());
    }

    @Test
    public void testSetLengthTruncatesString() {
        StrBuilder sb = new StrBuilder("hello world");
        sb.setLength(5);
        Assertions.assertEquals(5, sb.length());
        Assertions.assertEquals("hello", sb.toString());
    }

    @Test
    public void testSetLengthToSameLength() {
        StrBuilder sb = new StrBuilder("hello");
        sb.setLength(5);
        Assertions.assertEquals(5, sb.length());
        Assertions.assertEquals("hello", sb.toString());
    }

    @Test
    public void testSetLengthToZero() {
        StrBuilder sb = new StrBuilder("hello");
        sb.setLength(0);
        Assertions.assertEquals(0, sb.length());
        Assertions.assertEquals("", sb.toString());
    }
}