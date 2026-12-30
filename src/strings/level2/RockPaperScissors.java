package strings.level2;

import java.util.Scanner;

public class RockPaperScissors {
    public static String getComputerChoice() {
        int random = (int) (Math.random() * 3);
        if (random == 0) {
            return "rock";
        } else if (random == 1) {
            return "paper";
        } else {
            return "scissors";
        }
    }

    public static String determineWinner(String userChoice, String computerChoice) {
        if (userChoice.equals(computerChoice)) {
            return "Draw";
        }
        if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
            return "Player";
        }
        return "Computer";
    }

    public static String[][] calculateStats(int playerWins, int computerWins, int totalGames) {
        double playerAvg = (double) playerWins / totalGames;
        double computerAvg = (double) computerWins / totalGames;
        double playerPct = playerAvg * 100.0;
        double computerPct = computerAvg * 100.0;

        String[][] stats = new String[2][4];
        stats[0][0] = "Player";
        stats[0][1] = String.valueOf(playerWins);
        stats[0][2] = String.format("%.2f", playerAvg);
        stats[0][3] = String.format("%.2f%%", playerPct);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f", computerAvg);
        stats[1][3] = String.format("%.2f%%", computerPct);

        return stats;
    }

    public static void displayResults(String[][] games, String[][] stats) {
        System.out.println("\nGame\tPlayer\t\tComputer\tWinner");
        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" + games[i][0] + "\t\t" + games[i][1] + "\t\t" + games[i][2]);
        }

        System.out.println("\nEntity\t\tWins\tAverage\tWin %");
        for (int i = 0; i < stats.length; i++) {
            System.out.println(stats[i][0] + "\t\t" + stats[i][1] + "\t" + stats[i][2] + "\t" + stats[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int totalGames = input.nextInt();

        String[][] games = new String[totalGames][3];
        int playerWins = 0;
        int computerWins = 0;

        for (int i = 0; i < totalGames; i++) {
            System.out.print("Game " + (i + 1) + " - Enter rock, paper, or scissors: ");
            String userChoice = input.next().toLowerCase();
            String computerChoice = getComputerChoice();
            String winner = determineWinner(userChoice, computerChoice);

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            }

            games[i][0] = userChoice;
            games[i][1] = computerChoice;
            games[i][2] = winner;
        }

        String[][] stats = calculateStats(playerWins, computerWins, totalGames);
        displayResults(games, stats);

        input.close();
    }
}