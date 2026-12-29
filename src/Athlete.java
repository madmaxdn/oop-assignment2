public class Athlete {
    private static int nextId = 1;
    private final int id;
    private String name;
    private int age;
    private double rating;
    private final Stats stats;
    private Coach coach;

    public Athlete(String name, int age, double rating,
                   int wins, int losses, Coach coach) {
        setName(name);
        setAge(age);
        setRating(rating);
        this.stats = new Stats(wins, losses);
        setCoach(coach);
        this.id = nextId++;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 16 || age > 60) {
            throw new IllegalArgumentException("Invalid age");
        } else {
            this.age = age;
        }
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 100) {
            throw new IllegalArgumentException("Invalid rating");
        } else {
            this.rating = rating;
        }
    }

    public void setCoach(Coach coach) {
        if (coach == null) {
            throw new IllegalArgumentException("Invalid coach");
        } else {
            this.coach = coach;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getRating() {
        return rating;
    }

    public String getCoachName() {
        return coach.getName();
    }
    public void winCompetition() {
        stats.addWin();
    }

    public void loseCompetition() {
        stats.addLoss();
    }

    public int getWins() {
        return stats.getWins();
    }

    public int getLosses() {
        return stats.getLosses();
    }

    public int getTotalCompetitions() {
        return stats.getTotalCompetitions();
    }

    protected double baseScore() {
        return rating + stats.getWins() * 2;
    }

    public double calculateScore() {
        return baseScore();
    }

    public String describe() {
        return "Athlete: " + name;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nName: " + name +
                "\nAge: " + age +
                "\nRating: " + rating +
                "\nCoach: " + coach.getName() +
                "\n" + stats;
    }
}