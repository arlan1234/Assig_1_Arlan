public class FitnessApp {
    private String appName;

    public FitnessApp(String appName) {
        this.appName = appName;
    }

    @Override
    public String toString() {
        return "Фитнес-приложение: " + appName;
    }
}