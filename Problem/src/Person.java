public class Person {

    private String name;
    private Problem[] problems;
    private int numberOfProblem;

    public Person(String name) {
        this.name = name;
        this.problems = new Problem[10];
        this.numberOfProblem = 0;

    }


    public String getName() {
        return name;
    }


    public int getNumberOfProblems() {
        return numberOfProblem;
    }

    public void addProblem(Problem problem) {
        problems[numberOfProblem] = problem;
        numberOfProblem++;
    }

    public void solveProblem(String problemName) {
        for (int index = 0; index < numberOfProblem; index++) {
            if (problems[index].getName().equals(problemName)) {
                problems[index].solve();
            }
        }
    }

    public Problem[] tellProblems() {
        int numberOfUnsolved = 0;
        for (int index = 0; index < numberOfProblem; index++) {
            if (!problems[index].isSolved()) {
                numberOfUnsolved++;

            }
        }

        Problem[] unsolvedProblems = new Problem[numberOfUnsolved];
        int position = 0;
        for (int index = 0; index < numberOfProblem; index++) {
            if (!problems[index].isSolved()) {
                unsolvedProblems[position] = problems[index];
                position++;
            }
        }
        return unsolvedProblems;
    }

}

