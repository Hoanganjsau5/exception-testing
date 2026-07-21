import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.Fraction;

public class InvertTest {
    
    @Test
    public void testInvertPositiveFraction() {
        Fraction fraction = Fraction.getFraction(2, 3);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(3, 2), inverted);
    }
    
    @Test
    public void testInvertNegativeFraction() {
        Fraction fraction = Fraction.getFraction(-3, 4);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(-4, 3), inverted);
    }
    
    @Test
    public void testInvertWholeNumber() {
        Fraction fraction = Fraction.getFraction(5, 1);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(1, 5), inverted);
    }
    
    @Test
    public void testInvertZeroThrowsException() {
        Fraction zero = Fraction.ZERO;
        Assertions.assertThrows(ArithmeticException.class, () -> zero.invert());
    }
    
    @Test
    public void testInvertOne() {
        Fraction one = Fraction.ONE;
        Fraction inverted = one.invert();
        Assertions.assertEquals(Fraction.ONE, inverted);
    }
}