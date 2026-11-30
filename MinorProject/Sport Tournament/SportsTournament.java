
import java.util.Scanner;

class Team {
    String name;
    int matches, wins, losses, draws, points;

    Team(String name) {
        this.name = name;
        matches = wins = losses = draws = points = 0;
    }

    void updateResult(String result) {
        matches++;

        if (result.equalsIgnoreCase("win")) {
            wins++;
            points += 2;
        } else if (result.equalsIgnoreCase("draw")) {
            draws++;
            points++;
        } else if (result.equalsIgnoreCase("loss")) {
            losses++;
        }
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

    // Display Teams
    static void displayTeams(Team[] arr, int n) {

        if (n == 0) {
            System.out.println("No teams available!");
            return;
        }

        System.out.println("\n========== TEAM DETAILS ==========");

        System.out.printf("%-18s %-8s %-6s %-6s %-6s %-6s%n",
                "Team", "Matches", "Wins",
                "Loss", "Draw", "Points");

        for (int i = 0; i < n; i++) {
            Team t = arr[i];

            System.out.printf("%-18s %-8d %-6d %-6d %-6d %-6d%n",
                    t.name, t.matches, t.wins,
                    t.losses, t.draws, t.points);
        }
    }

    // Update Match Result
    static void updateResult() {

        System.out.print("Enter Team Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (teams[i].name.equalsIgnoreCase(name)) {

                System.out.print("Enter result (win/loss/draw): ");
                String result = sc.nextLine();

                if (result.equalsIgnoreCase("win")
                        || result.equalsIgnoreCase("loss")
                        || result.equalsIgnoreCase("draw")) {

                    teams[i].updateResult(result);
                    System.out.println("Result updated successfully!");

                } else {
                    System.out.println("Invalid result!");
                }

                return;
            }
        }

        System.out.println("Team not found!");
    }

    // Copy Array
    static Team[] copyTeams() {
        Team[] copy = new Team[count];

        for (int i = 0; i < count; i++) {
            copy[i] = teams[i];
        }

        return copy;
    }

    // Swap Teams
    static void swap(Team[] arr, int i, int j) {
        Team temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Heapify
    static void heapify(Team[] arr, int n, int i) {

        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n &&
                arr[left].points < arr[smallest].points) {
            smallest = left;
        }

        if (right < n &&
                arr[right].points < arr[smallest].points) {
            smallest = right;
        }

        if (smallest != i) {
            swap(arr, i, smallest);
            heapify(arr, n, smallest);
        }
    }

    // Heap Sort
    static void heapSort(Team[] arr, int n) {

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    // Quick Sort
    static void quickSort(Team[] arr, int low, int high) {

        if (low < high) {

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Partition
    static int partition(Team[] arr, int low, int high) {

        int pivot = arr[high].points;
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j].points >= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    // Heap Sort Leaderboard
    static void showHeapRanking() {

        Team[] copy = copyTeams();

        heapSort(copy, count);

        System.out.println("\n===== HEAP SORT LEADERBOARD =====");

        displayTeams(copy, count);
    }

    // Quick Sort Leaderboard
    static void showQuickRanking() {

        Team[] copy = copyTeams();

        quickSort(copy, 0, count - 1);

        System.out.println("\n===== QUICK SORT LEADERBOARD =====");

        displayTeams(copy, count);
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println(" SPORTS TOURNAMENT RANKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Team");
            System.out.println("2. Display All Teams");
            System.out.println("3. Update Match Result");
            System.out.println("4. Heap Sort Ranking");
            System.out.println("5. Quick Sort Ranking");
            System.out.println("6. Exit");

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
                    displayTeams(teams, count);
                    break;

                case 3:
                    updateResult();
                    break;

                case 4:
                    showHeapRanking();
                    break;

                case 5:
                    showQuickRanking();
                    break;

                case 6:
                    System.out.println("Thank you for using Sports Tournament Ranking System!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
