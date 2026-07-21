import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.Fraction;

public class FractionTest {
    @Test
    public void testConstructorWithDenominatorZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            new Fraction(1, 0);
        });
    }

    @Test
    public void testConstructorWithValidInput() {
        Fraction fraction = new Fraction(1, 2);
        Assertions.assertEquals(1, fraction.getNumerator());
        Assertions.assertEquals(2, fraction.getDenominator());
    }
}