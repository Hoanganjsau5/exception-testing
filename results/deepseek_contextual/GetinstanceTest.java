import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.FastDateFormat;
import java.util.Locale;
import java.util.TimeZone;

public class GetinstanceTest {

    @Test
    public void testGetInstanceWithValidParameters() {
        FastDateFormat instance = FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), Locale.US);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testGetInstanceWithNullPattern() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            FastDateFormat.getInstance(null, TimeZone.getDefault(), Locale.US);
        });
    }

    @Test
    public void testGetInstanceWithNullTimeZone() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            FastDateFormat.getInstance("yyyy-MM-dd", null, Locale.US);
        });
    }

    @Test
    public void testGetInstanceWithNullLocale() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            FastDateFormat.getInstance("yyyy-MM-dd", TimeZone.getDefault(), null);
        });
    }

    @Test
    public void testGetInstanceWithAllNullParameters() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            FastDateFormat.getInstance(null, null, null);
        });
    }
}