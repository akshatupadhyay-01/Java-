package MinorProject;
import java.util.Scanner;

class Team {
    String name;
    int matches;
    int wins;
    int losses;
    int draws;
    int points;

    Team(String name) {
        this.name = name;
        this.matches = 0;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.points = 0;
    }
}

public class SportsTournament {

    static Team[] teams = new Team[100];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    // Add Team
    static void addTeam() {

        if (count >= teams.length) {
            System.out.println("Team limit reached!");
            return;
        }

        System.out.print("Enter Team Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (teams[i].name.equalsIgnoreCase(name)) {
                System.out.println("Team already exists!");
                return;
            }
        }

        teams[count++] = new Team(name);

        System.out.println("Team added successfully!");
    }

    // Display All Teams
    static void displayTeams() {

        if (count == 0) {
            System.out.println("No teams available!");
            return;
        }

        System.out.println("\n========== TEAM DETAILS ==========");

        System.out.printf("%-18s %-8s %-6s %-6s %-6s %-6s%n",
                "Team", "Matches", "Wins",
                "Loss", "Draw", "Points");

        for (int i = 0; i < count; i++) {

            Team t = teams[i];

            System.out.printf("%-18s %-8d %-6d %-6d %-6d %-6d%n",
                    t.name, t.matches, t.wins,
                    t.losses, t.draws, t.points);
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println(" SPORTS TOURNAMENT RANKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Team");
            System.out.println("2. Display Teams");
            System.out.println("3. Exit");

            System.out.print("Enter Your Choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    addTeam();
                    break;

                case 2:
                    displayTeams();
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
