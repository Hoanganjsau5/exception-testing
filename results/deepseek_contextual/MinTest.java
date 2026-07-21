import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.NumberUtils;

public class MinTest {
    @Test
    public void testMinWithNullArray() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            NumberUtils.min((int[]) null);
        });
    }

    @Test
    public void testMinWithEmptyArray() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            NumberUtils.min(new int[]{});
        });
    }

    @Test
    public void testMinWithSingleElement() {
        int result = NumberUtils.min(new int[]{5});
        Assertions.assertEquals(5, result);
    }

    @Test
    public void testMinWithPositiveNumbers() {
        int result = NumberUtils.min(new int[]{1, 2, 3});
        Assertions.assertEquals(1, result);
    }

    @Test
    public void testMinWithNegativeNumbers() {
        int result = NumberUtils.min(new int[]{-5, -2, -10});
        Assertions.assertEquals(-10, result);
    }

    @Test
    public void testMinWithMixedNumbers() {
        int result = NumberUtils.min(new int[]{-3, 0, 7, -1});
        Assertions.assertEquals(-3, result);
    }

    @Test
    public void testMinWithDuplicateMinimum() {
        int result = NumberUtils.min(new int[]{4, 4, 4});
        Assertions.assertEquals(4, result);
    }

    @Test
    public void testMinWithIntegerMaxValue() {
        int result = NumberUtils.min(new int[]{Integer.MAX_VALUE, 100, 200});
        Assertions.assertEquals(100, result);
    }

    @Test
    public void testMinWithIntegerMinValue() {
        int result = NumberUtils.min(new int[]{Integer.MIN_VALUE, -100, -200});
        Assertions.assertEquals(Integer.MIN_VALUE, result);
    }
}