public class Main {
    public static void main(String[] args) {

        System.out.println("---- OBJECT CREATION ----");

        Coach coach1 = new Coach("Pep Guardiola", 15);
        Coach coach2 = new Coach("Bob Bowman", 20);

        Footballer player1 = new Footballer(
                "Neymar", 25, 90, 10, 3, coach1, 30);

        Swimmer swimmer1 = new Swimmer(
                "Phelps", 28, 98, 20, 2, coach2, 500);

        ProfessionalFootballer player2 = new ProfessionalFootballer(
                "Messi", 27, 96, 15, 4, coach1, 50, 50000);

        System.out.println(player1);
        System.out.println("------------------");
        System.out.println(swimmer1);
        System.out.println("------------------");
        System.out.println(player2);

        System.out.println("---- INHERITED METHODS ----");

        player1.setAge(26);
        player1.setRating(92);

        System.out.println("New age: " + player1.getAge());
        System.out.println("New rating: " + player1.getRating());

        player2.scoreGoal();

        System.out.println("Messi goals: " + player2.getGoals());
        System.out.println("Messi ID: " + player2.getId());

        System.out.println("---- OWN METHODS ----");

        player1.scoreGoal();
        swimmer1.swim(200);
        player2.increaseSalary(5000);

        System.out.println("Neymar goals: " + player1.getGoals());
        System.out.println("Phelps distance: " + swimmer1.getDistance());
        System.out.println("Messi salary: " + player2.getSalary());

        System.out.println("---- OVERRIDDEN METHODS ----");

        System.out.println(player1.describe());
        System.out.println(swimmer1.describe());
        System.out.println(player2.describe());

        System.out.println("Neymar score: " + player1.calculateScore());
        System.out.println("Phelps score: " + swimmer1.calculateScore());
        System.out.println("Messi score: " + player2.calculateScore());

        System.out.println("---- COMPOSITION ----");

        System.out.println("Neymar wins before: " + player1.getWins());
        System.out.println("Messi wins before: " + player2.getWins());

        player1.winCompetition();
        player1.winCompetition();
        player1.loseCompetition();

        System.out.println("Neymar wins after: " + player1.getWins());
        System.out.println("Messi wins after: " + player2.getWins());
        System.out.println("Neymar losses: " + player1.getLosses());
        System.out.println("Total competitions: " +
                player1.getTotalCompetitions());

        System.out.println("---- AGGREGATION ----");

        System.out.println("Before changing coach name:");

        System.out.println("Neymar coach: " + player1.getCoachName());
        System.out.println("Messi coach: " + player2.getCoachName());

        coach1.setName("Zidane");

        System.out.println("After changing coach name:");

        System.out.println("Neymar coach: " + player1.getCoachName());
        System.out.println("Messi coach: " + player2.getCoachName());

        System.out.println("---- EXCEPTION HANDLING ----");

        try {
            player1.setAge(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            swimmer1.swim(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            player2.increaseSalary(-5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new Coach("", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new Stats(-5, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues successfully");
    }
}