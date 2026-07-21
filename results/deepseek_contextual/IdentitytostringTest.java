import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ObjectUtils;

public class IdentitytostringTest {
    @Test
    public void testIdentityToStringWithNonNullObject() {
        StringBuilder sb = new StringBuilder();
        ObjectUtils.identityToString(sb, "hello");
        Assertions.assertTrue(sb.toString().contains("hello@"));
    }

    @Test
    public void testIdentityToStringWithNullObject() {
        StringBuilder sb = new StringBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> {
            ObjectUtils.identityToString(sb, null);
        });
    }

    @Test
    public void testIdentityToStringWithNullAppendable() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            ObjectUtils.identityToString(null, "test");
        });
    }
}