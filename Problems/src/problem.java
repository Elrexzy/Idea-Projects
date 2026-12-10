package Problems;

import java.util.ArrayList;
import java.util.List;

public class Person {

    private String name;

    private List<Problem> problems = new ArrayList<>();

    public Person(String personName) {

        name = personName;
    }

    public void addProblem(Problem problem) {

        problems.add(problem);
    }

    public void solveProblem(Problem problem) {

        problem.solve();
    }

    public int recountUnsolvedProblems() {
        int count = 0;
        for (int index = 0; index < problems.size(); index++) {
            Problem problem = problems.get(index);

            if (problem.isSolved() == false) {
                count = count + 1;
            }
        }

        return count;
    }
}