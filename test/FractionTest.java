import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Comprehensive test suite for the Fraction ADT.
 * 
 * Testing Strategy:
 * 
 * Constructor (Creator):
 * - Partitions: positive/negative numerator, positive/negative denominator
 * - Edge cases: zero numerator, denominator = 0 (should throw exception)
 * - Simplification: fractions that need simplification
 * 
 * add (Producer):
 * - Partitions: positive + positive, positive + negative, negative + negative
 * - Edge cases: adding zero, result needs simplification
 * 
 * multiply (Producer):
 * - Partitions: positive * positive, positive * negative, negative * negative
 * - Edge cases: multiply by zero, multiply by one
 * 
 * divide (Producer):
 * - Partitions: positive / positive, positive / negative, negative / negative
 * - Edge cases: divide by one, division by zero (should throw exception)
 * 
 * Observers (getNumerator, getDenominator, toDouble):
 * - Test that they correctly return the simplified representation
 * - Test with various partitions of fractions
 */
public class FractionTest {
    
    // Tests for Creator: Constructor
    
    @Test
    public void testConstructorPositiveFraction() {
        Fraction f = new Fraction(3, 4);
        assertEquals(3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }
    
    @Test
    public void testConstructorNegativeNumerator() {
        Fraction f = new Fraction(-3, 4);
        assertEquals(-3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }
    
    @Test
    public void testConstructorNegativeDenominator() {
        Fraction f = new Fraction(3, -4);
        assertEquals(-3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }
    
    @Test
    public void testConstructorBothNegative() {
        Fraction f = new Fraction(-3, -4);
        assertEquals(3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }
    
    @Test
    public void testConstructorZeroNumerator() {
        Fraction f = new Fraction(0, 5);
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorZeroDenominator() {
        new Fraction(5, 0);
    }
    
    @Test
    public void testConstructorSimplification() {
        Fraction f = new Fraction(6, 9);
        assertEquals(2, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }
    
    @Test
    public void testConstructorSimplificationNegative() {
        Fraction f = new Fraction(-8, 12);
        assertEquals(-2, f.getNumerator());
        assertEquals(3, f.getDenominator());
    }
    
    // Tests for Creator: Static factory methods
    
    @Test
    public void testOfMethod() {
        Fraction f = Fraction.of(5);
        assertEquals(5, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }
    
    @Test
    public void testZeroMethod() {
        Fraction f = Fraction.zero();
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }
    
    @Test
    public void testOneMethod() {
        Fraction f = Fraction.one();
        assertEquals(1, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }
    
    // Tests for Observer: toDouble
    
    @Test
    public void testToDoublePositive() {
        Fraction f = new Fraction(1, 2);
        assertEquals(0.5, f.toDouble(), 0.0001);
    }
    
    @Test
    public void testToDoubleNegative() {
        Fraction f = new Fraction(-3, 4);
        assertEquals(-0.75, f.toDouble(), 0.0001);
    }
    
    @Test
    public void testToDoubleZero() {
        Fraction f = new Fraction(0, 1);
        assertEquals(0.0, f.toDouble(), 0.0001);
    }
    
    // Tests for Producer: add
    
    @Test
    public void testAddPositiveFractions() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);
        Fraction result = f1.add(f2);
        assertEquals(5, result.getNumerator());
        assertEquals(6, result.getDenominator());
    }
    
    @Test
    public void testAddPositiveAndNegative() {
        Fraction f1 = new Fraction(3, 4);
        Fraction f2 = new Fraction(-1, 2);
        Fraction result = f1.add(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(4, result.getDenominator());
    }
    
    @Test
    public void testAddNegativeFractions() {
        Fraction f1 = new Fraction(-1, 3);
        Fraction f2 = new Fraction(-1, 6);
        Fraction result = f1.add(f2);
        assertEquals(-1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }
    
    @Test
    public void testAddWithZero() {
        Fraction f1 = new Fraction(2, 5);
        Fraction f2 = Fraction.zero();
        Fraction result = f1.add(f2);
        assertEquals(2, result.getNumerator());
        assertEquals(5, result.getDenominator());
    }
    
    @Test
    public void testAddResultNeedsSimplification() {
        Fraction f1 = new Fraction(1, 4);
        Fraction f2 = new Fraction(1, 4);
        Fraction result = f1.add(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }
    
    @Test
    public void testAddImmutability() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);
        f1.add(f2);
        // Check that f1 and f2 are unchanged
        assertEquals(1, f1.getNumerator());
        assertEquals(2, f1.getDenominator());
        assertEquals(1, f2.getNumerator());
        assertEquals(3, f2.getDenominator());
    }
    
    // Tests for Producer: subtract
    
    @Test
    public void testSubtractPositiveFractions() {
        Fraction f1 = new Fraction(3, 4);
        Fraction f2 = new Fraction(1, 4);
        Fraction result = f1.subtract(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }
    
    @Test
    public void testSubtractResultNegative() {
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 3);
        Fraction result = f1.subtract(f2);
        assertEquals(-1, result.getNumerator());
        assertEquals(3, result.getDenominator());
    }
    
    @Test
    public void testSubtractZero() {
        Fraction f1 = new Fraction(5, 7);
        Fraction f2 = Fraction.zero();
        Fraction result = f1.subtract(f2);
        assertEquals(5, result.getNumerator());
        assertEquals(7, result.getDenominator());
    }
    
    // Tests for Producer: multiply
    
    @Test
    public void testMultiplyPositiveFractions() {
        Fraction f1 = new Fraction(2, 3);
        Fraction f2 = new Fraction(3, 4);
        Fraction result = f1.multiply(f2);
        assertEquals(1, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }
    
    @Test
    public void testMultiplyPositiveAndNegative() {
        Fraction f1 = new Fraction(2, 5);
        Fraction f2 = new Fraction(-3, 7);
        Fraction result = f1.multiply(f2);
        assertEquals(-6, result.getNumerator());
        assertEquals(35, result.getDenominator());
    }
    
    @Test
    public void testMultiplyNegativeFractions() {
        Fraction f1 = new Fraction(-1, 2);
        Fraction f2 = new Fraction(-3, 4);
        Fraction result = f1.multiply(f2);
        assertEquals(3, result.getNumerator());
        assertEquals(8, result.getDenominator());
    }
    
    @Test
    public void testMultiplyByZero() {
        Fraction f1 = new Fraction(5, 7);
        Fraction f2 = Fraction.zero();
        Fraction result = f1.multiply(f2);
        assertEquals(0, result.getNumerator());
        assertEquals(1, result.getDenominator());
    }
    
    @Test
    public void testMultiplyByOne() {
        Fraction f1 = new Fraction(3, 5);
        Fraction f2 = Fraction.one();
        Fraction result = f1.multiply(f2);
        assertEquals(3, result.getNumerator());
        assertEquals(5, result.getDenominator());
    }
    
    @Test
    public void testMultiplyImmutability() {
        Fraction f1 = new Fraction(2, 3);
        Fraction f2 = new Fraction(3, 4);
        f1.multiply(f2);
        // Check that f1 and f2 are unchanged
        assertEquals(2, f1.getNumerator());
        assertEquals(3, f1.getDenominator());
        assertEquals(3, f2.getNumerator());
        assertEquals(4, f2.getDenominator());
    }
    
    // Tests for Producer: divide
    
    @Test
    public void testDividePositiveFractions() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 4);
        Fraction result = f1.divide(f2);
        assertEquals(2, result.getNumerator());
        assertEquals(1, result.getDenominator());
    }
    
    @Test
    public void testDividePositiveByNegative() {
        Fraction f1 = new Fraction(3, 4);
        Fraction f2 = new Fraction(-2, 5);
        Fraction result = f1.divide(f2);
        assertEquals(-15, result.getNumerator());
        assertEquals(8, result.getDenominator());
    }
    
    @Test
    public void testDivideNegativeFractions() {
        Fraction f1 = new Fraction(-2, 3);
        Fraction f2 = new Fraction(-4, 5);
        Fraction result = f1.divide(f2);
        assertEquals(5, result.getNumerator());
        assertEquals(6, result.getDenominator());
    }
    
    @Test
    public void testDivideByOne() {
        Fraction f1 = new Fraction(7, 9);
        Fraction f2 = Fraction.one();
        Fraction result = f1.divide(f2);
        assertEquals(7, result.getNumerator());
        assertEquals(9, result.getDenominator());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZero() {
        Fraction f1 = new Fraction(5, 7);
        Fraction f2 = Fraction.zero();
        f1.divide(f2);
    }
    
    // Tests for Producer: reciprocal
    
    @Test
    public void testReciprocalPositive() {
        Fraction f = new Fraction(3, 4);
        Fraction result = f.reciprocal();
        assertEquals(4, result.getNumerator());
        assertEquals(3, result.getDenominator());
    }
    
    @Test
    public void testReciprocalNegative() {
        Fraction f = new Fraction(-2, 5);
        Fraction result = f.reciprocal();
        assertEquals(-5, result.getNumerator());
        assertEquals(2, result.getDenominator());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testReciprocalOfZero() {
        Fraction f = Fraction.zero();
        f.reciprocal();
    }
    
    // Tests for Producer: negate
    
    @Test
    public void testNegatePositive() {
        Fraction f = new Fraction(3, 5);
        Fraction result = f.negate();
        assertEquals(-3, result.getNumerator());
        assertEquals(5, result.getDenominator());
    }
    
    @Test
    public void testNegateNegative() {
        Fraction f = new Fraction(-4, 7);
        Fraction result = f.negate();
        assertEquals(4, result.getNumerator());
        assertEquals(7, result.getDenominator());
    }
    
    @Test
    public void testNegateZero() {
        Fraction f = Fraction.zero();
        Fraction result = f.negate();
        assertEquals(0, result.getNumerator());
        assertEquals(1, result.getDenominator());
    }
    
    // Tests for Producer: abs
    
    @Test
    public void testAbsPositive() {
        Fraction f = new Fraction(3, 4);
        Fraction result = f.abs();
        assertEquals(3, result.getNumerator());
        assertEquals(4, result.getDenominator());
    }
    
    @Test
    public void testAbsNegative() {
        Fraction f = new Fraction(-5, 6);
        Fraction result = f.abs();
        assertEquals(5, result.getNumerator());
        assertEquals(6, result.getDenominator());
    }
    
    // Tests for Observer: toString
    
    @Test
    public void testToStringFraction() {
        Fraction f = new Fraction(3, 4);
        assertEquals("3/4", f.toString());
    }
    
    @Test
    public void testToStringWholeNumber() {
        Fraction f = new Fraction(5, 1);
        assertEquals("5", f.toString());
    }
    
    @Test
    public void testToStringNegative() {
        Fraction f = new Fraction(-2, 3);
        assertEquals("-2/3", f.toString());
    }
    
    // Tests for Observer: equals
    
    @Test
    public void testEqualsIdenticalFractions() {
        Fraction f1 = new Fraction(2, 3);
        Fraction f2 = new Fraction(2, 3);
        assertTrue(f1.equals(f2));
    }
    
    @Test
    public void testEqualsSimplifiedFractions() {
        Fraction f1 = new Fraction(2, 3);
        Fraction f2 = new Fraction(4, 6);
        assertTrue(f1.equals(f2));
    }
    
    @Test
    public void testEqualsDifferentFractions() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(2, 3);
        assertFalse(f1.equals(f2));
    }
    
    @Test
    public void testEqualsWithNonFraction() {
        Fraction f = new Fraction(1, 2);
        assertFalse(f.equals("1/2"));
    }
    
    // Tests for Observer: hashCode
    
    @Test
    public void testHashCodeConsistency() {
        Fraction f1 = new Fraction(3, 4);
        Fraction f2 = new Fraction(3, 4);
        assertEquals(f1.hashCode(), f2.hashCode());
    }
    
    @Test
    public void testHashCodeSimplifiedFractions() {
        Fraction f1 = new Fraction(2, 4);
        Fraction f2 = new Fraction(1, 2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }
}
