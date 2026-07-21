import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;
import java.util.Comparator;

public class RangeTest {
    @Test
    public void testRangeWithComparator() {
        Comparator<Integer> reverseComparator = Comparator.reverseOrder();
        Range<Integer> range = Range.between(10, 1, reverseComparator);
        Assertions.assertTrue(range.contains(5));
        Assertions.assertTrue(range.contains(10));
        Assertions.assertTrue(range.contains(1));
        Assertions.assertFalse(range.contains(11));
        Assertions.assertFalse(range.contains(0));
    }

    @Test
    public void testRangeWithComparatorNullThrowsException() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            Range.between(1, 10, null);
        });
    }

    @Test
    public void testRangeWithComparatorAndEqualElements() {
        Comparator<String> comparator = Comparator.naturalOrder();
        Range<String> range = Range.between("hello", "hello", comparator);
        Assertions.assertTrue(range.contains("hello"));
        Assertions.assertFalse(range.contains("world"));
    }

    @Test
    public void testRangeWithCustomComparator() {
        Comparator<String> lengthComparator = Comparator.comparingInt(String::length);
        Range<String> range = Range.between("a", "aaaa", lengthComparator);
        Assertions.assertTrue(range.contains("bb"));
        Assertions.assertTrue(range.contains("a"));
        Assertions.assertTrue(range.contains("aaaa"));
        Assertions.assertFalse(range.contains("aaaaa"));
        Assertions.assertFalse(range.contains(""));
    }
}