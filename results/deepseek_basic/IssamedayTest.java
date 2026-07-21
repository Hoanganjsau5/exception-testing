import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.DateUtils;
import java.util.Date;
import java.util.Calendar;

public class IssamedayTest {
    @Test
    public void testIsSameDaySameDate() {
        Date date1 = new Date();
        Date date2 = new Date(date1.getTime());
        Assertions.assertTrue(DateUtils.isSameDay(date1, date2));
    }

    @Test
    public void testIsSameDayDifferentDay() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.DAY_OF_MONTH, 1);
        Date date1 = cal1.getTime();
        Date date2 = cal2.getTime();
        Assertions.assertFalse(DateUtils.isSameDay(date1, date2));
    }

    @Test
    public void testIsSameDaySameDayDifferentTime() {
        Calendar cal1 = Calendar.getInstance();
        cal1.set(Calendar.HOUR_OF_DAY, 10);
        cal1.set(Calendar.MINUTE, 0);
        cal1.set(Calendar.SECOND, 0);
        Calendar cal2 = Calendar.getInstance();
        cal2.set(Calendar.HOUR_OF_DAY, 14);
        cal2.set(Calendar.MINUTE, 30);
        cal2.set(Calendar.SECOND, 0);
        cal2.set(Calendar.DAY_OF_MONTH, cal1.get(Calendar.DAY_OF_MONTH));
        cal2.set(Calendar.MONTH, cal1.get(Calendar.MONTH));
        cal2.set(Calendar.YEAR, cal1.get(Calendar.YEAR));
        Date date1 = cal1.getTime();
        Date date2 = cal2.getTime();
        Assertions.assertTrue(DateUtils.isSameDay(date1, date2));
    }

    @Test
    public void testIsSameDayNullFirstArgument() {
        Date date = new Date();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(null, date);
        });
    }

    @Test
    public void testIsSameDayNullSecondArgument() {
        Date date = new Date();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(date, null);
        });
    }

    @Test
    public void testIsSameDayBothNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(null, null);
        });
    }
}