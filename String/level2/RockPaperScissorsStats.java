import java.util.Scanner;

public class RockPaperScissorsStats {
    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        if (choice == 0) return "rock";
        if (choice == 1) return "paper";
        return "scissors";
    }

    public static String determineWinner(String userChoice, String computerChoice) {
        userChoice = userChoice.toLowerCase();
        if (userChoice.equals(computerChoice)) {
            return "Draw";
        }
        if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
            (userChoice.equals("paper") && computerChoice.equals("rock")) ||
            (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
            return "User";
        }
        return "Computer";
    }

    public static String[][] calculateStats(int userWins, int computerWins, int totalGames) {
        double userAvg = (double) userWins / totalGames;
        double compAvg = (double) computerWins / totalGames;
        double userPct = userAvg * 100.0;
        double compPct = compAvg * 100.0;

        return new String[][]{
            {"User", String.valueOf(userWins), String.format("%.2f", userAvg), String.format("%.2f%%", userPct)},
            {"Computer", String.valueOf(computerWins), String.format("%.2f", compAvg), String.format("%.2f%%", compPct)}
        };
    }

    public static void displayResults(String[][] gameHistory, String[][] stats) {
        System.out.println("
--- Game Results ---");
        System.out.printf("%-8s %-15s %-15s %-12s%n", "Game", "User Choice", "Computer", "Winner");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < gameHistory.length; i++) {
            System.out.printf("%-8d %-15s %-15s %-12s%n",
                (i + 1), gameHistory[i][0], gameHistory[i][1], gameHistory[i][2]);
        }

        System.out.println("
--- Overall Statistics ---");
        System.out.printf("%-12s %-10s %-15s %-15s%n", "Player", "Wins", "Average Wins", "Win Percentage");
        System.out.println("----------------------------------------------------");
        for (String[] row : stats) {
            System.out.printf("%-12s %-10s %-15s %-15s%n", row[0], row[1], row[2], row[3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of games to play: ");
        int numGames = scanner.nextInt();

        String[][] gameHistory = new String[numGames][3];
        int userWins = 0;
        int computerWins = 0;

        for (int i = 0; i < numGames; i++) {
            System.out.print("Game " + (i + 1) + " - Enter rock, paper, or scissors: ");
            String userChoice = scanner.next().toLowerCase();
            String computerChoice = getComputerChoice();
            String winner = determineWinner(userChoice, computerChoice);

            if (winner.equals("User")) userWins++;
            else if (winner.equals("Computer")) computerWins++;

            gameHistory[i][0] = userChoice;
            gameHistory[i][1] = computerChoice;
            gameHistory[i][2] = winner;
        }

        String[][] stats = calculateStats(userWins, computerWins, numGames);
        displayResults(gameHistory, stats);
        scanner.close();
    }
}
