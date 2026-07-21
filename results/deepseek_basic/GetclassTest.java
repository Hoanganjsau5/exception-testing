import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.ClassUtils;

public class GetclassTest {
    
    @Test
    public void testGetClassWithValidClassName() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("java.lang.String");
        Assertions.assertEquals(String.class, result);
    }
    
    @Test
    public void testGetClassWithPrimitive() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("int");
        Assertions.assertEquals(int.class, result);
    }
    
    @Test
    public void testGetClassWithArray() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("java.lang.String[]");
        Assertions.assertEquals(String[].class, result);
    }
    
    @Test
    public void testGetClassWithPrimitiveArray() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("int[]");
        Assertions.assertEquals(int[].class, result);
    }
    
    @Test
    public void testGetClassWithInnerClass() throws ClassNotFoundException {
        Class<?> result = ClassUtils.getClass("java.lang.Thread.State");
        Assertions.assertEquals(Thread.State.class, result);
    }
    
    @Test
    public void testGetClassWithNullClassName() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            ClassUtils.getClass(null);
        });
    }
    
    @Test
    public void testGetClassWithEmptyClassName() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            ClassUtils.getClass("");
        });
    }
    
    @Test
    public void testGetClassWithInvalidClassName() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            ClassUtils.getClass("com.nonexistent.Foo");
        });
    }
}