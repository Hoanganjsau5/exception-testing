import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.NumberUtils;

public class MinTest {
    
    @Test
    public void testMinWithPositiveNumbers() {
        int[] array = {5, 3, 8, 1, 9};
        Assertions.assertEquals(1, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithNegativeNumbers() {
        int[] array = {-5, -3, -8, -1, -9};
        Assertions.assertEquals(-9, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithMixedNumbers() {
        int[] array = {-5, 0, 8, -1, 9};
        Assertions.assertEquals(-5, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithSingleElement() {
        int[] array = {42};
        Assertions.assertEquals(42, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithDuplicateValues() {
        int[] array = {3, 3, 3, 3};
        Assertions.assertEquals(3, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithAllZeros() {
        int[] array = {0, 0, 0};
        Assertions.assertEquals(0, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithIntegerMaxValues() {
        int[] array = {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        Assertions.assertEquals(Integer.MIN_VALUE, NumberUtils.min(array));
    }
    
    @Test
    public void testMinWithNullArray() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            NumberUtils.min((int[]) null);
        });
    }
    
    @Test
    public void testMinWithEmptyArray() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            NumberUtils.min(new int[0]);
        });
    }
}