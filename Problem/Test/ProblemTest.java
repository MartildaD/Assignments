import org.junit.Test;

import static org.junit.Assert.*;

public class ProblemTest {

    @Test


    public void testThatProblemIsCreatedWithJustANameAndType() {
        Problem problem = new Problem("Rent is due", ProblemType.FINANCIAL);
        assertEquals("Rent is due", problem.getName());
        assertEquals(ProblemType.FINANCIAL, problem.getType());
    }

    @Test
    public void testThatNewProblemIsNotSolved() {
        Problem problem = new Problem("Rent is due", ProblemType.FINANCIAL);
        assertFalse(problem.isSolved());
    }

    @Test
    public void testThatProblemCanBeSolved() {
        Problem problem = new Problem("Laptop won't boot", ProblemType.TECHNICAL);
        problem.solve();
        assertTrue(problem.isSolved());
    }


}
