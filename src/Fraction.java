/**
 * Fraction represents an immutable rational number with a numerator and denominator.
 * 
 * Abstract Data Type (ADT) Design:
 * - Creators: constructor, static factory methods
 * - Producers: add, subtract, multiply, divide (return new Fraction objects)
 * - Observers: getNumerator, getDenominator, toDouble, toString
 * - Mutators: NONE (immutable)
 * 
 * Representation Invariant:
 * - denominator != 0
 * - fraction is in simplified form (GCD of numerator and denominator is 1)
 * - denominator is always positive
 * 
 * Abstraction Function:
 * AF(numerator, denominator) = numerator / denominator
 */
public class Fraction {
    
    // Representation
    private final int numerator;
    private final int denominator;
    
    // Representation invariant:
    //   denominator != 0
    //   gcd(abs(numerator), abs(denominator)) == 1
    //   denominator > 0
    
    // Abstraction function:
    //   AF(numerator, denominator) = the rational number numerator/denominator
    
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (int is immutable)
    
    /**
     * Creator: Constructs a Fraction with the given numerator and denominator.
     * Automatically simplifies the fraction and ensures denominator is positive.
     * 
     * @param numerator the numerator of the fraction
     * @param denominator the denominator of the fraction
     * @throws IllegalArgumentException if denominator is zero
     */
    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        
        // Ensure denominator is positive
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        
        // Simplify the fraction
        int gcd = gcd(Math.abs(numerator), Math.abs(denominator));
        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
        
        checkRep();
    }
    
    /**
     * Creator: Static factory method to create a Fraction from an integer.
     * 
     * @param value the integer value
     * @return a Fraction representing the integer
     */
    public static Fraction of(int value) {
        return new Fraction(value, 1);
    }
    
    /**
     * Creator: Static factory method to create a Fraction representing zero.
     * 
     * @return a Fraction representing 0/1
     */
    public static Fraction zero() {
        return new Fraction(0, 1);
    }
    
    /**
     * Creator: Static factory method to create a Fraction representing one.
     * 
     * @return a Fraction representing 1/1
     */
    public static Fraction one() {
        return new Fraction(1, 1);
    }
    
    /**
     * Observer: Returns the numerator of this fraction.
     * 
     * @return the numerator
     */
    public int getNumerator() {
        return numerator;
    }
    
    /**
     * Observer: Returns the denominator of this fraction.
     * 
     * @return the denominator
     */
    public int getDenominator() {
        return denominator;
    }
    
    /**
     * Observer: Returns the double value of this fraction.
     * 
     * @return the decimal representation of this fraction
     */
    public double toDouble() {
        return (double) numerator / denominator;
    }
    
    /**
     * Producer: Adds this fraction to another fraction.
     * Returns a new Fraction; does not modify this fraction.
     * 
     * @param other the fraction to add
     * @return a new Fraction representing the sum
     */
    public Fraction add(Fraction other) {
        int newNumerator = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }
    
    /**
     * Producer: Subtracts another fraction from this fraction.
     * Returns a new Fraction; does not modify this fraction.
     * 
     * @param other the fraction to subtract
     * @return a new Fraction representing the difference
     */
    public Fraction subtract(Fraction other) {
        int newNumerator = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }
    
    /**
     * Producer: Multiplies this fraction by another fraction.
     * Returns a new Fraction; does not modify this fraction.
     * 
     * @param other the fraction to multiply by
     * @return a new Fraction representing the product
     */
    public Fraction multiply(Fraction other) {
        int newNumerator = this.numerator * other.numerator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }
    
    /**
     * Producer: Divides this fraction by another fraction.
     * Returns a new Fraction; does not modify this fraction.
     * 
     * @param other the fraction to divide by
     * @return a new Fraction representing the quotient
     * @throws IllegalArgumentException if other is zero
     */
    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        int newNumerator = this.numerator * other.denominator;
        int newDenominator = this.denominator * other.numerator;
        return new Fraction(newNumerator, newDenominator);
    }
    
    /**
     * Producer: Returns the reciprocal of this fraction.
     * 
     * @return a new Fraction representing 1/this
     * @throws IllegalArgumentException if this fraction is zero
     */
    public Fraction reciprocal() {
        if (numerator == 0) {
            throw new IllegalArgumentException("Cannot take reciprocal of zero");
        }
        return new Fraction(denominator, numerator);
    }
    
    /**
     * Producer: Returns the negation of this fraction.
     * 
     * @return a new Fraction representing -this
     */
    public Fraction negate() {
        return new Fraction(-numerator, denominator);
    }
    
    /**
     * Observer: Returns the absolute value of this fraction.
     * 
     * @return a new Fraction representing |this|
     */
    public Fraction abs() {
        return new Fraction(Math.abs(numerator), denominator);
    }
    
    /**
     * Helper method to compute the greatest common divisor.
     * 
     * @param a first number
     * @param b second number
     * @return the GCD of a and b
     */
    private static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
    
    /**
     * Checks the representation invariant.
     * Throws an exception if the invariant is violated.
     */
    private void checkRep() {
        assert denominator != 0 : "Denominator cannot be zero";
        assert denominator > 0 : "Denominator must be positive";
        assert gcd(Math.abs(numerator), Math.abs(denominator)) == 1 : "Fraction must be in simplified form";
    }
    
    /**
     * Observer: Returns a string representation of this fraction.
     * 
     * @return string in the form "numerator/denominator"
     */
    @Override
    public String toString() {
        if (denominator == 1) {
            return String.valueOf(numerator);
        }
        return numerator + "/" + denominator;
    }
    
    /**
     * Observer: Checks if this fraction equals another object.
     * 
     * @param obj the object to compare with
     * @return true if obj is a Fraction with the same value
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction other = (Fraction) obj;
        return this.numerator == other.numerator && this.denominator == other.denominator;
    }
    
    /**
     * Observer: Returns the hash code of this fraction.
     * 
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return numerator * 31 + denominator;
    }
}
