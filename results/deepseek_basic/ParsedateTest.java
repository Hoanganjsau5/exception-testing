import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.time.DateUtils;
import java.text.ParseException;
import java.util.Date;
import java.util.Calendar;

public class ParsedateTest {
    @Test
    public void testParseDateWithValidPattern() throws ParseException {
        String dateString = "2023-01-15";
        String[] patterns = {"yyyy-MM-dd"};
        Date result = DateUtils.parseDate(dateString, patterns);
        Calendar cal = Calendar.getInstance();
        cal.setTime(result);
        Assertions.assertEquals(2023, cal.get(Calendar.YEAR));
        Assertions.assertEquals(Calendar.JANUARY, cal.get(Calendar.MONTH));
        Assertions.assertEquals(15, cal.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void testParseDateWithMultiplePatterns() throws ParseException {
        String dateString = "01/15/2023";
        String[] patterns = {"yyyy-MM-dd", "MM/dd/yyyy"};
        Date result = DateUtils.parseDate(dateString, patterns);
        Calendar cal = Calendar.getInstance();
        cal.setTime(result);
        Assertions.assertEquals(2023, cal.get(Calendar.YEAR));
        Assertions.assertEquals(Calendar.JANUARY, cal.get(Calendar.MONTH));
        Assertions.assertEquals(15, cal.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void testParseDateThrowsParseExceptionForInvalidDate() {
        String dateString = "invalid-date";
        String[] patterns = {"yyyy-MM-dd"};
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate(dateString, patterns);
        });
    }

    @Test
    public void testParseDateThrowsParseExceptionForNullString() {
        String[] patterns = {"yyyy-MM-dd"};
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate(null, patterns);
        });
    }

    @Test
    public void testParseDateThrowsParseExceptionForNullPatterns() {
        String dateString = "2023-01-15";
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate(dateString, (String[]) null);
        });
    }

    @Test
    public void testParseDateWithEmptyPatterns() {
        String dateString = "2023-01-15";
        String[] patterns = {};
        Assertions.assertThrows(ParseException.class, () -> {
            DateUtils.parseDate(dateString, patterns);
        });
    }

    @Test
    public void testParseDateWithDifferentDateFormat() throws ParseException {
        String dateString = "15-Jan-2023";
        String[] patterns = {"dd-MMM-yyyy"};
        Date result = DateUtils.parseDate(dateString, patterns);
        Calendar cal = Calendar.getInstance();
        cal.setTime(result);
        Assertions.assertEquals(2023, cal.get(Calendar.YEAR));
        Assertions.assertEquals(Calendar.JANUARY, cal.get(Calendar.MONTH));
        Assertions.assertEquals(15, cal.get(Calendar.DAY_OF_MONTH));
    }
}