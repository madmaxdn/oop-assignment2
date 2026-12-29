public class Footballer extends Athlete {
    private int goals;

    public Footballer(String name, int age, double rating,
                      int wins, int losses, Coach coach, int goals) {
        super(name, age, rating, wins, losses, coach);

        if (goals < 0) {
            throw new IllegalArgumentException("Invalid goals");
        } else {
            this.goals = goals;
        }
    }

    public int getGoals() {
        return goals;
    }

    public void scoreGoal() {
        goals++;
    }

    @Override
    public double calculateScore() {
        return baseScore() + goals * 3;
    }

    @Override
    public String describe() {
        return super.describe() + ", Footballer";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nGoals: " + goals;
    }
}