import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ClassUtils;

public class GetclassTest {
    @Test
    public void testGetClassValid() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("java.lang.String");
        Assertions.assertEquals(String.class, result);
    }

    @Test
    public void testGetClassInvalid() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            ClassUtils.getClass("nonexistent.class.Name");
        });
    }

    @Test
    public void testGetClassNull() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            ClassUtils.getClass(null);
        });
    }
}