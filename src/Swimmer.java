public class Swimmer extends Athlete {
    private int distance;

    public Swimmer(String name, int age, double rating,
                   int wins, int losses, Coach coach, int distance) {
        super(name, age, rating, wins, losses, coach);

        if (distance < 0) {
            throw new IllegalArgumentException("Invalid distance");
        } else {
            this.distance = distance;
        }
    }

    public int getDistance() {
        return distance;
    }

    public void swim(int meters) {
        if (meters <= 0) {
            throw new IllegalArgumentException("Invalid meters");
        } else {
            distance += meters;
        }
    }

    @Override
    public double calculateScore() {
        return baseScore() + distance * 0.1;
    }

    @Override
    public String describe() {
        return super.describe() + ", Swimmer";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nDistance: " + distance + " meters";
    }
}