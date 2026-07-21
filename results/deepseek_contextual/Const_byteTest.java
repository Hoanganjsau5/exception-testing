import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ObjectUtils;

public class Const_byteTest {
    @Test
    public void testConstByteValid() {
        byte result = ObjectUtils.CONST_BYTE(10);
        Assertions.assertEquals((byte)10, result);
    }

    @Test
    public void testConstByteMinValue() {
        byte result = ObjectUtils.CONST_BYTE(-128);
        Assertions.assertEquals((byte)-128, result);
    }

    @Test
    public void testConstByteMaxValue() {
        byte result = ObjectUtils.CONST_BYTE(127);
        Assertions.assertEquals((byte)127, result);
    }

    @Test
    public void testConstByteZero() {
        byte result = ObjectUtils.CONST_BYTE(0);
        Assertions.assertEquals((byte)0, result);
    }

    @Test
    public void testConstByteThrowsExceptionForValueBelowMin() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ObjectUtils.CONST_BYTE(-129);
        });
    }

    @Test
    public void testConstByteThrowsExceptionForValueAboveMax() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ObjectUtils.CONST_BYTE(128);
        });
    }
}