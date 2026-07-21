import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.DateUtils;
import java.text.ParseException;
import java.util.Date;
import java.util.Calendar;

public class ParsedateTest {

    @Test
    public void testParseDateSuccess() throws ParseException {
        Date result = DateUtils.parseDate("2024-01-01", "yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        cal.setTime(result);
        Assertions.assertEquals(2024, cal.get(Calendar.YEAR));
        Assertions.assertEquals(Calendar.JANUARY, cal.get(Calendar.MONTH));
        Assertions.assertEquals(1, cal.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void testParseDateWithMultiplePatterns() throws ParseException {
        Date result = DateUtils.parseDate("01/02/2024", "yyyy-MM-dd", "MM/dd/yyyy");
        Calendar cal = Calendar.getInstance();
        cal.setTime(result);
        Assertions.assertEquals(2024, cal.get(Calendar.YEAR));
        Assertions.assertEquals(Calendar.FEBRUARY, cal.get(Calendar.MONTH));
        Assertions.assertEquals(1, cal.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void testParseDateThrowsExceptionForInvalidPattern() {
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate("2024-01-01", "dd/MM/yyyy");
        });
    }

    @Test
    public void testParseDateThrowsExceptionForNullString() {
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate(null, "yyyy-MM-dd");
        });
    }

    @Test
    public void testParseDateThrowsExceptionForEmptyPatterns() {
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate("2024-01-01");
        });
    }
}