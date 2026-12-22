package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(4, calc.subtract(9, 5));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void dividesTwoNumbers() {
        assertEquals(3, calc.divide(10, 3));
    }
    @Test
void scoreForFiveReturnsSixteen() {
    assertEquals(16, calc.score(5));
}

@Test
void scoreForTenReturnsTwentySix() {
    assertEquals(26, calc.score(10));
}

@Test
void scoreForTwentyReturnsFortySix() {
    assertEquals(46, calc.score(20));
}

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
    }
    @Test
void deliberateFailureForE1() {
    Calculator calculator = new Calculator();
    assertEquals(999, calculator.score(5));
}
}
