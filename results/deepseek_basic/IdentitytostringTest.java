import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ObjectUtils;
import java.io.IOException;
import java.io.StringWriter;

public class IdentitytostringTest {
    @Test
    public void testIdentityToStringWithNonNullObject() throws IOException {
        StringWriter writer = new StringWriter();
        Object obj = new Object();
        ObjectUtils.identityToString(writer, obj);
        String result = writer.toString();
        Assertions.assertTrue(result.startsWith(obj.getClass().getName() + "@"));
        Assertions.assertTrue(result.contains(Integer.toHexString(System.identityHashCode(obj))));
    }

    @Test
    public void testIdentityToStringWithNullObject() throws IOException {
        StringWriter writer = new StringWriter();
        ObjectUtils.identityToString(writer, null);
        Assertions.assertEquals("null", writer.toString());
    }

    @Test
    public void testIdentityToStringWithNullAppendable() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            ObjectUtils.identityToString(null, new Object());
        });
    }

    @Test
    public void testIdentityToStringWithStringBuilder() throws IOException {
        StringBuilder sb = new StringBuilder();
        Object obj = new Object();
        ObjectUtils.identityToString(sb, obj);
        String result = sb.toString();
        Assertions.assertTrue(result.startsWith(obj.getClass().getName() + "@"));
        Assertions.assertTrue(result.contains(Integer.toHexString(System.identityHashCode(obj))));
    }

    @Test
    public void testIdentityToStringWithStringBuffer() throws IOException {
        StringBuffer sb = new StringBuffer();
        Object obj = new Object();
        ObjectUtils.identityToString(sb, obj);
        String result = sb.toString();
        Assertions.assertTrue(result.startsWith(obj.getClass().getName() + "@"));
        Assertions.assertTrue(result.contains(Integer.toHexString(System.identityHashCode(obj))));
    }

    @Test
    public void testIdentityToStringWithCustomObject() throws IOException {
        StringWriter writer = new StringWriter();
        CustomObject obj = new CustomObject();
        ObjectUtils.identityToString(writer, obj);
        String result = writer.toString();
        Assertions.assertTrue(result.startsWith(obj.getClass().getName() + "@"));
        Assertions.assertTrue(result.contains(Integer.toHexString(System.identityHashCode(obj))));
    }

    private static class CustomObject {
        // Custom class for testing
    }
}