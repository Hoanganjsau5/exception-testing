import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.Fraction;

public class InvertTest {
    
    @Test
    public void testInvertPositiveFraction() {
        Fraction fraction = Fraction.getFraction(3, 4);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(4, 3), inverted);
    }
    
    @Test
    public void testInvertNegativeFraction() {
        Fraction fraction = Fraction.getFraction(-2, 5);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(-5, 2), inverted);
    }
    
    @Test
    public void testInvertWholeNumber() {
        Fraction fraction = Fraction.getFraction(5, 1);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(1, 5), inverted);
    }
    
    @Test
    public void testInvertOne() {
        Fraction fraction = Fraction.ONE;
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.ONE, inverted);
    }
    
    @Test
    public void testInvertNegativeOne() {
        Fraction fraction = Fraction.getFraction(-1, 1);
        Fraction inverted = fraction.invert();
        Assertions.assertEquals(Fraction.getFraction(-1, 1), inverted);
    }
    
    @Test
    public void testInvertThrowsArithmeticExceptionForZero() {
        Fraction fraction = Fraction.ZERO;
        Assertions.assertThrows(ArithmeticException.class, () -> fraction.invert());
    }
}