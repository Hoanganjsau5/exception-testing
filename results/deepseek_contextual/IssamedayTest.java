import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.DateUtils;
import java.util.Date;
import java.util.Calendar;

public class IssamedayTest {

    @Test
    public void testIsSameDayWithNullFirstArgument() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(null, new Date());
        });
    }

    @Test
    public void testIsSameDayWithNullSecondArgument() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(new Date(), null);
        });
    }

    @Test
    public void testIsSameDayWithBothNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            DateUtils.isSameDay(null, null);
        });
    }

    @Test
    public void testIsSameDayWithSameDate() {
        Date date = new Date();
        Assertions.assertTrue(DateUtils.isSameDay(date, date));
    }

    @Test
    public void testIsSameDayWithTwoDifferentDatesSameDay() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal2.set(Calendar.HOUR_OF_DAY, 23);
        cal2.set(Calendar.MINUTE, 59);
        cal2.set(Calendar.SECOND, 59);
        cal2.set(Calendar.MILLISECOND, 999);
        Assertions.assertTrue(DateUtils.isSameDay(cal1.getTime(), cal2.getTime()));
    }

    @Test
    public void testIsSameDayWithDifferentDays() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.DAY_OF_MONTH, 1);
        Assertions.assertFalse(DateUtils.isSameDay(cal1.getTime(), cal2.getTime()));
    }

    @Test
    public void testIsSameDayWithDifferentMonths() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.MONTH, 1);
        Assertions.assertFalse(DateUtils.isSameDay(cal1.getTime(), cal2.getTime()));
    }

    @Test
    public void testIsSameDayWithDifferentYears() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.YEAR, 1);
        Assertions.assertFalse(DateUtils.isSameDay(cal1.getTime(), cal2.getTime()));
    }
}