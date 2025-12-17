public class User {
    private String name;
    private WorkoutPlan plan;

    public User(String name, WorkoutPlan plan) {
        this.name = name;
        this.plan = plan;
    }

    public String getName() {
        return name;
    }

    public WorkoutPlan getPlan() {
        return plan;
    }

    @Override
    public String toString() {
        return name + " → " + plan;
    }
}