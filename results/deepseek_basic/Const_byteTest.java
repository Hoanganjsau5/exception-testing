import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ObjectUtils;

public class Const_byteTest {
    @Test
    public void testConstByte() {
        Assertions.assertEquals((byte) 0, ObjectUtils.CONST_BYTE(0));
        Assertions.assertEquals((byte) 1, ObjectUtils.CONST_BYTE(1));
        Assertions.assertEquals((byte) -1, ObjectUtils.CONST_BYTE(-1));
        Assertions.assertEquals((byte) 127, ObjectUtils.CONST_BYTE(127));
        Assertions.assertEquals((byte) -128, ObjectUtils.CONST_BYTE(-128));
        Assertions.assertEquals((byte) 255, ObjectUtils.CONST_BYTE(255));
        Assertions.assertEquals((byte) 256, ObjectUtils.CONST_BYTE(256));
    }
}