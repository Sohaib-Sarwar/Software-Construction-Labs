/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable data type representing the addition of two expressions.
 */
public class Plus implements Expression {
    
    private final Expression left;
    private final Expression right;
    
    // Abstraction function:
    //   AF(left, right) = the expression representing left + right
    // Representation invariant:
    //   left != null, right != null
    // Safety from rep exposure:
    //   All fields are private and final
    //   Expression is immutable so no defensive copying needed
    
    /**
     * Create an addition expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Plus(Expression left, Expression right) {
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
     * The format is "left + right" with spaces around the operator.
     * Parentheses are added around operands that are also Plus or Times expressions
     * to ensure the correct grouping is preserved.
     */
    @Override
    public String toString() {
        String leftStr = left.toString();
        String rightStr = right.toString();
        
        // Add parentheses around left operand if it's a binary operation
        if (left instanceof Plus || left instanceof Times) {
            leftStr = "(" + leftStr + ")";
        }
        
        // Add parentheses around right operand if it's a binary operation
        if (right instanceof Plus || right instanceof Times) {
            rightStr = "(" + rightStr + ")";
        }
        
        return leftStr + " + " + rightStr;
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if thatObject is a Plus expression with structurally
     * equal left and right operands in the same order.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Plus)) {
            return false;
        }
        Plus that = (Plus) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    /**
     * @return hash code value consistent with equals()
     */
    @Override
    public int hashCode() {
        return left.hashCode() + 37 * right.hashCode();
    }
}
