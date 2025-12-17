public class WorkoutPlan implements Comparable<WorkoutPlan> {
    private String planName;
    private int difficultyLevel;

    public WorkoutPlan(String planName, int difficultyLevel) {
        this.planName = planName;
        this.difficultyLevel = difficultyLevel;
    }

    public String getPlanName() {
        return planName;
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    @Override
    public int compareTo(WorkoutPlan other) {
        return Integer.compare(this.difficultyLevel, other.difficultyLevel);
    }

    @Override
    public String toString() {
        return planName + " (сложность: " + difficultyLevel + "/5)";
    }
}


