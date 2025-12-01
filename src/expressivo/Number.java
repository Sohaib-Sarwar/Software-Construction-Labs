/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable data type representing a numeric constant in an expression.
 * Numeric constants are nonnegative integers or floating-point numbers.
 */
public class Number implements Expression {
    
    private final double value;
    
    // Abstraction function:
    //   AF(value) = the numeric constant with value equal to value
    // Representation invariant:
    //   value >= 0
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (double is immutable)
    
    /**
     * Create a numeric constant.
     * @param value the numeric value, must be nonnegative
     */
    public Number(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be nonnegative");
        }
        this.value = value;
        checkRep();
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert value >= 0 : "value must be nonnegative";
    }
    
    /**
     * @return a parsable representation of this expression.
     * The string will be formatted as an integer if the value is a whole number,
     * otherwise as a decimal number.
     */
    @Override
    public String toString() {
        // Format as integer if the value is a whole number
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.format("%.0f", value);
        }
        return String.valueOf(value);
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Number with the same numeric value.
     * Integers that can be represented exactly as a double are considered equal
     * (e.g., 1 equals 1.0).
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) {
            return false;
        }
        Number that = (Number) thatObject;
        return this.value == that.value;
    }
    
    /**
     * @return hash code value consistent with equals()
     */
    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
