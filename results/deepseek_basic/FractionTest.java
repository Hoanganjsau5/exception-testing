import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.math.Fraction;

public class FractionTest {
    
    @Test
    public void testFractionCreation() {
        Fraction fraction = Fraction.getFraction(3, 4);
        Assertions.assertEquals(3, fraction.getNumerator());
        Assertions.assertEquals(4, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithNegativeNumerator() {
        Fraction fraction = Fraction.getFraction(-3, 4);
        Assertions.assertEquals(-3, fraction.getNumerator());
        Assertions.assertEquals(4, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithNegativeDenominator() {
        Fraction fraction = Fraction.getFraction(3, -4);
        Assertions.assertEquals(-3, fraction.getNumerator());
        Assertions.assertEquals(4, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithBothNegative() {
        Fraction fraction = Fraction.getFraction(-3, -4);
        Assertions.assertEquals(3, fraction.getNumerator());
        Assertions.assertEquals(4, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithZeroNumerator() {
        Fraction fraction = Fraction.getFraction(0, 5);
        Assertions.assertEquals(0, fraction.getNumerator());
        Assertions.assertEquals(1, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithZeroDenominator() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            Fraction.getFraction(1, 0);
        });
    }
    
    @Test
    public void testFractionReduction() {
        Fraction fraction = Fraction.getFraction(2, 4);
        Assertions.assertEquals(1, fraction.getNumerator());
        Assertions.assertEquals(2, fraction.getDenominator());
    }
    
    @Test
    public void testFractionWithOne() {
        Fraction fraction = Fraction.getFraction(1, 1);
        Assertions.assertEquals(1, fraction.getNumerator());
        Assertions.assertEquals(1, fraction.getDenominator());
    }
}