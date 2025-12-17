public class Main {
    public static void main(String[] args) {
        FitnessApp app = new FitnessApp("1Fit");

        WorkoutPlan plan1 = new WorkoutPlan("Split", 4);
        WorkoutPlan plan2 = new WorkoutPlan("Full Body", 3);

        User user1 = new User("Arlan", plan1);
        User user2 = new User("Isa", plan2);

        System.out.println(app);
        System.out.println(user1);
        System.out.println(user2);

        int result = user1.getPlan().compareTo(user2.getPlan());

        if (result > 0) {
            System.out.println("Arlan имеет более сложную тренировку, чем Isa");
        } else if (result < 0) {
            System.out.println("Isa имеет более сложную тренировку, чем Arlan");
        } else {
            System.out.println("Arlan и Isa имеют тренировки одинаковой сложности");
        }
    }
}