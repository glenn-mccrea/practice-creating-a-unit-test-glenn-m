import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//The test class mirrors the name of the class being tested (with Test at the
//end)
//The test method name clearly describes what is being tested
//The test can run independently and doesn’t rely on other tests
//There is at least one test for the normal (“happy path”) case
//There is at least one test for an edge case or unusual input
//The test uses appropriate assertions to verify behavior

class SubtractTest {

        @Test
        void twoMinusThreeShouldEqualNegativeOne(){
            Subtract subtractCalc = new Subtract();
            assertEquals(-1, subtractCalc.subtractNumbers(2,3));
        }

        @Test
        void tenMinusSixShouldEqualFour(){
            Subtract subtractCalc = new Subtract();
            assertEquals(4, subtractCalc.subtractNumbers(10,6));
        }

        //This one is the edge case.
        @Test
        void subtractingNegativeNumbersShouldWorkCorrectly() {
            Subtract subtractCalc = new Subtract();
            assertEquals(7, subtractCalc.subtractNumbers(5, -2));
            assertEquals(-7, subtractCalc.subtractNumbers(-5, 2));
        }
}