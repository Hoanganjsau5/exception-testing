import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;

public class ContainsTest {

    @Test
    public void testContainsWithIntegerInRange() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(5));
    }

    @Test
    public void testContainsWithIntegerAtMinimum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(1));
    }

    @Test
    public void testContainsWithIntegerAtMaximum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(10));
    }

    @Test
    public void testContainsWithIntegerBelowMinimum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertFalse(range.contains(0));
    }

    @Test
    public void testContainsWithIntegerAboveMaximum() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertFalse(range.contains(11));
    }

    @Test
    public void testContainsWithStringInRange() {
        Range<String> range = Range.between("apple", "banana");
        Assertions.assertTrue(range.contains("avocado"));
    }

    @Test
    public void testContainsWithStringOutsideRange() {
        Range<String> range = Range.between("apple", "banana");
        Assertions.assertFalse(range.contains("zebra"));
    }

    @Test
    public void testContainsWithNullElement() {
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertThrows(NullPointerException.class, () -> range.contains(null));
    }

    @Test
    public void testContainsWithSingleElementRange() {
        Range<Integer> range = Range.is(5);
        Assertions.assertTrue(range.contains(5));
        Assertions.assertFalse(range.contains(4));
        Assertions.assertFalse(range.contains(6));
    }

    @Test
    public void testContainsWithCustomComparator() {
        Range<Integer> range = Range.between(1, 10, (a, b) -> b.compareTo(a));
        Assertions.assertTrue(range.contains(5));
        Assertions.assertTrue(range.contains(1));
        Assertions.assertTrue(range.contains(10));
        Assertions.assertFalse(range.contains(0));
        Assertions.assertFalse(range.contains(11));
    }
}