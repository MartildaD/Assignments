import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PersonTest {

    private Person person;

    @Before
    public void setUp(){
        person = new Person("Tunde");
    }


    @Test
    public void testThatPersonHasAName() {
        assertEquals("Tunde", person.getName());
    }

    @Test
    public void testThatNewPersonHasNOProblems(){
        assertEquals(0, person.getNumberOfProblems());
    }


    @Test
    public void testThatPersonCanAddAProblem() {
        person.addProblem(new Problem("Rent is due", ProblemType.FINANCIAL));
        assertEquals(1, person.getNumberOfProblems());
    }


    @Test
    public void testThatPersonCanSolveAProblem() {
        Problem rent = new Problem("Rent is due", ProblemType.FINANCIAL);
        person.addProblem(rent);
        person.solveProblem("Rent is due");
        assertTrue(rent.isSolved());
    }

    @Test
    public void testThatPersonTellsOnlyUnsolvedProblems() {
        person.addProblem(new Problem("Rent is due", ProblemType.FINANCIAL));
        person.addProblem(new Problem("Laptop won't boot", ProblemType.TECHNICAL));
        person.solveProblem("Laptop won't boot");
        assertEquals(1, person.tellProblems().length);
    }
}

