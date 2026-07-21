import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.text.StrBuilder;

public class CharatTest {
    @Test
    public void testCharAtValidIndex() {
        StrBuilder sb = new StrBuilder("hello");
        Assertions.assertEquals('h', sb.charAt(0));
        Assertions.assertEquals('e', sb.charAt(1));
        Assertions.assertEquals('l', sb.charAt(2));
        Assertions.assertEquals('l', sb.charAt(3));
        Assertions.assertEquals('o', sb.charAt(4));
    }

    @Test
    public void testCharAtNegativeIndex() {
        StrBuilder sb = new StrBuilder("hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.charAt(-1);
        });
    }

    @Test
    public void testCharAtIndexEqualToSize() {
        StrBuilder sb = new StrBuilder("hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.charAt(5);
        });
    }

    @Test
    public void testCharAtIndexGreaterThanSize() {
        StrBuilder sb = new StrBuilder("hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.charAt(10);
        });
    }

    @Test
    public void testCharAtEmptyBuilder() {
        StrBuilder sb = new StrBuilder();
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> {
            sb.charAt(0);
        });
    }

    @Test
    public void testCharAtSingleCharacter() {
        StrBuilder sb = new StrBuilder("a");
        Assertions.assertEquals('a', sb.charAt(0));
    }
}