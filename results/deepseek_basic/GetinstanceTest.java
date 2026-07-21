import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.FastDateFormat;
import java.util.TimeZone;
import java.util.Locale;

public class GetinstanceTest {

    @Test
    public void testGetInstanceWithValidPattern() {
        FastDateFormat instance = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), Locale.getDefault());
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceWithNullPattern() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            FastDateFormat.getInstance(null, TimeZone.getDefault(), Locale.getDefault());
        });
    }

    @Test
    public void testGetInstanceWithNullTimeZone() {
        FastDateFormat instance = FastDateFormat.getInstance("yyyy-MM-dd", null, Locale.getDefault());
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceWithNullLocale() {
        FastDateFormat instance = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), null);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceWithAllNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            FastDateFormat.getInstance(null, null, null);
        });
    }

    @Test
    public void testGetInstanceWithSpecificTimeZone() {
        TimeZone timeZone = TimeZone.getTimeZone("GMT+5:30");
        FastDateFormat instance = FastDateFormat.getInstance("HH:mm:ss", timeZone, Locale.US);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceWithSpecificLocale() {
        FastDateFormat instance = FastDateFormat.getInstance("dd/MM/yyyy", TimeZone.getDefault(), Locale.FRANCE);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceReturnsCachedInstance() {
        FastDateFormat instance1 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), Locale.getDefault());
        FastDateFormat instance2 = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), Locale.getDefault());
        Assertions.assertSame(instance1, instance2);
    }
}