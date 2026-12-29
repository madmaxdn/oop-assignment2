public class AthleteTest {
    public static void main(String[] args) {

        Coach coach1 = new Coach("Pep", 15);

        Footballer player1 = new Footballer(
                "Neymar", 25, 90, 10, 3, coach1, 30);

        Swimmer swimmer1 = new Swimmer(
                "Phelps", 28, 98, 20, 2, coach1, 500);

        ProfessionalFootballer player2 = new ProfessionalFootballer(
                "Messi", 27, 96, 15, 4, coach1, 50, 50000);
        if (player1.calculateScore() == 200) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        if (swimmer1.calculateScore() == 188) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        if (player2.getAge() == 27) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }

        if (player1.getId() != player2.getId()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.scoreGoal();
        if (player1.getGoals() == 31) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        swimmer1.swim(200);
        if (swimmer1.getDistance() == 700) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player2.increaseSalary(5000);
        if (player2.getSalary() == 55000) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.winCompetition();
        if (player1.getWins() == 11 && player2.getWins() == 15) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        coach1.setName("Zidane");
        if (player1.getCoachName().equals("Zidane") &&
                player2.getCoachName().equals("Zidane")) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.setAge(16);
        if (player1.getAge() == 16) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        try {
            player1.setRating(150);
            System.out.println("FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS");
        }

        try {
            new Stats(-5, 3);
            System.out.println("FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS");
        }
    }
}