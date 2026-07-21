import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.text.StrBuilder;

public class SetlengthTest {

    @Test
    public void testSetLengthToSmallerValue() {
        StrBuilder sb = new StrBuilder("Hello World");
        sb.setLength(5);
        Assertions.assertEquals("Hello", sb.toString());
        Assertions.assertEquals(5, sb.length());
    }

    @Test
    public void testSetLengthToLargerValue() {
        StrBuilder sb = new StrBuilder("Hello");
        sb.setLength(10);
        Assertions.assertEquals(10, sb.length());
        Assertions.assertEquals("Hello", sb.substring(0, 5));
        for (int i = 5; i < 10; i++) {
            Assertions.assertEquals('\0', sb.charAt(i));
        }
    }

    @Test
    public void testSetLengthToSameValue() {
        StrBuilder sb = new StrBuilder("Hello");
        sb.setLength(5);
        Assertions.assertEquals("Hello", sb.toString());
        Assertions.assertEquals(5, sb.length());
    }

    @Test
    public void testSetLengthToZero() {
        StrBuilder sb = new StrBuilder("Hello");
        sb.setLength(0);
        Assertions.assertEquals("", sb.toString());
        Assertions.assertEquals(0, sb.length());
    }

    @Test
    public void testSetLengthWithNegativeValue() {
        StrBuilder sb = new StrBuilder("Hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.setLength(-1);
        });
    }

    @Test
    public void testSetLengthOnEmptyBuilder() {
        StrBuilder sb = new StrBuilder();
        sb.setLength(5);
        Assertions.assertEquals(5, sb.length());
        for (int i = 0; i < 5; i++) {
            Assertions.assertEquals('\0', sb.charAt(i));
        }
    }
}