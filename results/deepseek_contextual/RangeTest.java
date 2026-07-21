import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;
import java.util.Comparator;

public class RangeTest {
    
    @Test
    public void testBetweenWithComparator() {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        Range<Integer> range = Range.between(1, 10, comparator);
        Assertions.assertTrue(range.contains(5));
        Assertions.assertEquals(Integer.valueOf(1), range.getMinimum());
        Assertions.assertEquals(Integer.valueOf(10), range.getMaximum());
    }
    
    @Test
    public void testBetweenWithNullComparator() {
        Range<Integer> range = Range.between(1, 10, null);
        Assertions.assertTrue(range.contains(5));
    }
    
    @Test
    public void testBetweenWithReversedElements() {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        Range<Integer> range = Range.between(10, 1, comparator);
        Assertions.assertEquals(Integer.valueOf(1), range.getMinimum());
        Assertions.assertEquals(Integer.valueOf(10), range.getMaximum());
    }
    
    @Test
    public void testBetweenWithNullElement1() {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Range.between(null, 10, comparator);
        });
    }
    
    @Test
    public void testBetweenWithNullElement2() {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Range.between(1, null, comparator);
        });
    }
    
    @Test
    public void testBetweenWithBothNullElements() {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Range.between(null, null, comparator);
        });
    }
    
    @Test
    public void testBetweenWithCustomComparator() {
        Comparator<String> lengthComparator = Comparator.comparingInt(String::length);
        Range<String> range = Range.between("a", "bbbb", lengthComparator);
        Assertions.assertTrue(range.contains("ccc"));
        Assertions.assertFalse(range.contains("aaaaa"));
    }
}