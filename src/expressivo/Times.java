/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable data type representing the multiplication of two expressions.
 */
public class Times implements Expression {
    
    private final Expression left;
    private final Expression right;
    
    // Abstraction function:
    //   AF(left, right) = the expression representing left * right
    // Representation invariant:
    //   left != null, right != null
    // Safety from rep exposure:
    //   All fields are private and final
    //   Expression is immutable so no defensive copying needed
    
    /**
     * Create a multiplication expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Times(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Operands must not be null");
        }
        this.left = left;
        this.right = right;
        checkRep();
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert left != null : "left must not be null";
        assert right != null : "right must not be null";
    }
    
    /**
     * @return a parsable representation of this expression.
     * The format is "left * right" with spaces around the operator.
     * Parentheses are added around Plus operands to preserve correct precedence,
     * and around Times operands to preserve grouping.
     */
    @Override
    public String toString() {
        String leftStr = left.toString();
        String rightStr = right.toString();
        
        // Add parentheses around left operand if it's a Plus (lower precedence)
        // or if it's a Times (to preserve grouping)
        if (left instanceof Plus || left instanceof Times) {
            leftStr = "(" + leftStr + ")";
        }
        
        // Add parentheses around right operand if it's a Plus (lower precedence)
        // or if it's a Times (to preserve grouping)
        if (right instanceof Plus || right instanceof Times) {
            rightStr = "(" + rightStr + ")";
        }
        
        return leftStr + " * " + rightStr;
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Times expression with structurally
     * equal left and right operands in the same order.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) {
            return false;
        }
        Times that = (Times) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    /**
     * @return hash code value consistent with equals()
     */
    @Override
    public int hashCode() {
        return left.hashCode() * 41 + right.hashCode();
    }
}
