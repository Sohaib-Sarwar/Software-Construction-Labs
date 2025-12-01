/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 */
public class ExpressionTest {

    // Testing strategy
    //
    // For Number:
    //   Partition on value: 0, positive integer, positive decimal
    //   Test: toString(), equals(), hashCode()
    //
    // For Variable:
    //   Partition on name: single letter, multiple letters, different cases
    //   Test: toString(), equals(), hashCode()
    //
    // For Plus:
    //   Partition on operands: Number+Number, Variable+Variable, Number+Variable,
    //                          Plus+..., Times+..., nested combinations
    //   Test: toString(), equals(), hashCode(), structural equality
    //
    // For Times:
    //   Partition on operands: Number*Number, Variable*Variable, Number*Variable,
    //                          Plus*..., Times*..., nested combinations
    //   Test: toString(), equals(), hashCode(), structural equality
    //
    // Test toString() format with spaces and parentheses
    // Test equals() for structural equality (same structure, same order)
    // Test equals() for inequality (different structure, different order)
    // Test hashCode() consistency with equals()
    // Test that concrete syntax (parentheses, whitespace) is not in AST
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // Tests for Number
    
    @Test
    public void testNumberZero() {
        Expression expr = new Number(0);
        assertEquals("0", expr.toString());
    }
    
    @Test
    public void testNumberPositiveInteger() {
        Expression expr = new Number(42);
        assertEquals("42", expr.toString());
    }
    
    @Test
    public void testNumberPositiveDecimal() {
        Expression expr = new Number(3.14);
        assertEquals("3.14", expr.toString());
    }
    
    @Test
    public void testNumberEqualsReflexive() {
        Expression expr = new Number(5);
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testNumberEqualsSameValue() {
        Expression expr1 = new Number(7);
        Expression expr2 = new Number(7);
        assertTrue(expr1.equals(expr2));
        assertTrue(expr2.equals(expr1));
    }
    
    @Test
    public void testNumberEqualsIntegerAndDecimal() {
        Expression expr1 = new Number(1);
        Expression expr2 = new Number(1.0);
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testNumberNotEqualsDifferentValue() {
        Expression expr1 = new Number(3);
        Expression expr2 = new Number(4);
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testNumberNotEqualsVariable() {
        Expression expr1 = new Number(1);
        Expression expr2 = new Variable("x");
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testNumberHashCodeConsistent() {
        Expression expr1 = new Number(10);
        Expression expr2 = new Number(10);
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // Tests for Variable
    
    @Test
    public void testVariableSingleLetter() {
        Expression expr = new Variable("x");
        assertEquals("x", expr.toString());
    }
    
    @Test
    public void testVariableMultipleLetters() {
        Expression expr = new Variable("foo");
        assertEquals("foo", expr.toString());
    }
    
    @Test
    public void testVariableMixedCase() {
        Expression expr = new Variable("aBc");
        assertEquals("aBc", expr.toString());
    }
    
    @Test
    public void testVariableEqualsReflexive() {
        Expression expr = new Variable("x");
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testVariableEqualsSameName() {
        Expression expr1 = new Variable("x");
        Expression expr2 = new Variable("x");
        assertTrue(expr1.equals(expr2));
        assertTrue(expr2.equals(expr1));
    }
    
    @Test
    public void testVariableNotEqualsDifferentName() {
        Expression expr1 = new Variable("x");
        Expression expr2 = new Variable("y");
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testVariableCaseSensitive() {
        Expression expr1 = new Variable("x");
        Expression expr2 = new Variable("X");
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testVariableNotEqualsNumber() {
        Expression expr1 = new Variable("x");
        Expression expr2 = new Number(1);
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testVariableHashCodeConsistent() {
        Expression expr1 = new Variable("x");
        Expression expr2 = new Variable("x");
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // Tests for Plus
    
    @Test
    public void testPlusNumberNumber() {
        Expression expr = new Plus(new Number(1), new Number(2));
        assertEquals("1 + 2", expr.toString());
    }
    
    @Test
    public void testPlusVariableVariable() {
        Expression expr = new Plus(new Variable("x"), new Variable("y"));
        assertEquals("x + y", expr.toString());
    }
    
    @Test
    public void testPlusNumberVariable() {
        Expression expr = new Plus(new Number(1), new Variable("x"));
        assertEquals("1 + x", expr.toString());
    }
    
    @Test
    public void testPlusWithParentheses() {
        Expression expr = new Plus(
            new Plus(new Number(1), new Number(2)),
            new Number(3)
        );
        assertEquals("(1 + 2) + 3", expr.toString());
    }
    
    @Test
    public void testPlusEqualsReflexive() {
        Expression expr = new Plus(new Number(1), new Variable("x"));
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testPlusEqualsSameStructure() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusNotEqualsReversedOrder() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Variable("x"), new Number(1));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusNotEqualsDifferentGrouping() {
        Expression expr1 = new Plus(new Plus(new Number(3), new Number(4)), new Number(5));
        Expression expr2 = new Plus(new Number(3), new Plus(new Number(4), new Number(5)));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusHashCodeConsistent() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // Tests for Times
    
    @Test
    public void testTimesNumberNumber() {
        Expression expr = new Times(new Number(2), new Number(3));
        assertEquals("2 * 3", expr.toString());
    }
    
    @Test
    public void testTimesVariableVariable() {
        Expression expr = new Times(new Variable("x"), new Variable("y"));
        assertEquals("x * y", expr.toString());
    }
    
    @Test
    public void testTimesNumberVariable() {
        Expression expr = new Times(new Number(2), new Variable("x"));
        assertEquals("2 * x", expr.toString());
    }
    
    @Test
    public void testTimesWithPlusNeedsParentheses() {
        Expression expr = new Times(
            new Plus(new Number(1), new Number(2)),
            new Number(3)
        );
        assertEquals("(1 + 2) * 3", expr.toString());
    }
    
    @Test
    public void testTimesWithTimesNeedsParentheses() {
        Expression expr = new Times(
            new Times(new Number(2), new Number(3)),
            new Number(4)
        );
        assertEquals("(2 * 3) * 4", expr.toString());
    }
    
    @Test
    public void testTimesEqualsReflexive() {
        Expression expr = new Times(new Number(2), new Variable("x"));
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testTimesEqualsSameStructure() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Number(2), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesNotEqualsReversedOrder() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Variable("x"), new Number(2));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesNotEqualsDifferentGrouping() {
        Expression expr1 = new Times(new Times(new Number(2), new Number(3)), new Number(4));
        Expression expr2 = new Times(new Number(2), new Times(new Number(3), new Number(4)));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesHashCodeConsistent() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Number(2), new Variable("x"));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // Tests for complex expressions
    
    @Test
    public void testComplexExpression1() {
        // (x + 1) * (y + 2)
        Expression expr = new Times(
            new Plus(new Variable("x"), new Number(1)),
            new Plus(new Variable("y"), new Number(2))
        );
        assertEquals("(x + 1) * (y + 2)", expr.toString());
    }
    
    @Test
    public void testComplexExpression2() {
        // x + y * z
        Expression expr = new Plus(
            new Variable("x"),
            new Times(new Variable("y"), new Variable("z"))
        );
        assertEquals("x + (y * z)", expr.toString());
    }
    
    @Test
    public void testComplexEqualsWithSameStructure() {
        Expression expr1 = new Plus(
            new Times(new Number(2), new Variable("x")),
            new Number(3)
        );
        Expression expr2 = new Plus(
            new Times(new Number(2), new Variable("x")),
            new Number(3)
        );
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testStructuralEqualityWithDifferentConcreteSyntax() {
        // 1+x should equal (1+x) and (1)+(x) because concrete syntax is not in AST
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testIntegerAndDecimalEquality() {
        // x + 1 should equal x + 1.000
        Expression expr1 = new Plus(new Variable("x"), new Number(1));
        Expression expr2 = new Plus(new Variable("x"), new Number(1.000));
        assertTrue(expr1.equals(expr2));
    }
    
}
