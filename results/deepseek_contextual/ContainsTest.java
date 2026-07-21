import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;

public class ContainsTest {

    @Test
    public void testContainsElementWithinRange() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(5));
    }

    @Test
    public void testContainsElementAtMinimum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(1));
    }

    @Test
    public void testContainsElementAtMaximum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(10));
    }

    @Test
    public void testContainsElementBelowMinimum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertFalse(range.contains(0));
    }

    @Test
    public void testContainsElementAboveMaximum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertFalse(range.contains(11));
    }

    @Test
    public void testContainsNullElement() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertThrows(NullPointerException.class, () -> range.contains(null));
    }

    @Test
    public void testContainsWithStringRange() {
        Range<String> range = Range.between("apple", "orange");
        Assertions.assertTrue(range.contains("banana"));
        Assertions.assertFalse(range.contains("zebra"));
    }

    @Test
    public void testContainsWithSingleElementRange() {
        Range<Integer> range = Range.is(5);
        Assertions.assertTrue(range.contains(5));
        Assertions.assertFalse(range.contains(4));
        Assertions.assertFalse(range.contains(6));
    }
}