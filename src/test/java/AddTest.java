import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//The test class mirrors the name of the class being tested (with Test at the
//end)
//The test method name clearly describes what is being tested
//The test can run independently and doesn’t rely on other tests
//There is at least one test for the normal (“happy path”) case
//There is at least one test for an edge case or unusual input
//The test uses appropriate assertions to verify behavior

class AddTest {

    @Test
    void twoPlusThreeShouldEqualFive(){
        Add addCalc = new Add();
        assertEquals(5, addCalc.addNumbers(2,3));
    }

    @Test
    void twoPlusSixShouldEqualEight(){
        Add addCalc = new Add();
        assertEquals(8, addCalc.addNumbers(2,6));
    }

    @Test
        //This one is my edge case
    void addingNegativeNumbersShouldWorkCorrectly() {
        Add addCalc = new Add();
        assertEquals(-3, addCalc.addNumbers(-1, -2));
        assertEquals(2, addCalc.addNumbers(-5, 7));
    }


}
