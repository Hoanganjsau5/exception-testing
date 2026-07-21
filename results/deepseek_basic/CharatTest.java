import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.text.StrBuilder;

public class CharatTest {
    
    @Test
    public void testCharAtValidIndex() {
        StrBuilder sb = new StrBuilder("Hello");
        Assertions.assertEquals('H', sb.charAt(0));
        Assertions.assertEquals('e', sb.charAt(1));
        Assertions.assertEquals('l', sb.charAt(2));
        Assertions.assertEquals('l', sb.charAt(3));
        Assertions.assertEquals('o', sb.charAt(4));
    }
    
    @Test
    public void testCharAtEmptyBuilder() {
        StrBuilder sb = new StrBuilder();
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> sb.charAt(0));
    }
    
    @Test
    public void testCharAtNegativeIndex() {
        StrBuilder sb = new StrBuilder("Hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> sb.charAt(-1));
    }
    
    @Test
    public void testCharAtIndexEqualToLength() {
        StrBuilder sb = new StrBuilder("Hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> sb.charAt(5));
    }
    
    @Test
    public void testCharAtIndexGreaterThanLength() {
        StrBuilder sb = new StrBuilder("Hello");
        Assertions.assertThrows(StringIndexOutOfBoundsException.class, () -> sb.charAt(10));
    }
    
    @Test
    public void testCharAtAfterAppend() {
        StrBuilder sb = new StrBuilder("Hello");
        sb.append(" World");
        Assertions.assertEquals(' ', sb.charAt(5));
        Assertions.assertEquals('W', sb.charAt(6));
        Assertions.assertEquals('d', sb.charAt(10));
    }
    
    @Test
    public void testCharAtAfterDelete() {
        StrBuilder sb = new StrBuilder("Hello World");
        sb.delete(5, 6);
        Assertions.assertEquals('W', sb.charAt(5));
        Assertions.assertEquals('d', sb.charAt(9));
    }
    
    @Test
    public void testCharAtSingleCharacter() {
        StrBuilder sb = new StrBuilder("A");
        Assertions.assertEquals('A', sb.charAt(0));
    }
}