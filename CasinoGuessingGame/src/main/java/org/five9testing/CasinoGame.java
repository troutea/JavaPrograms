package org.five9testing;
import java.util.Random;
import java.util.Scanner;

public class CasinoGame {

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();
    private final Player player;

    public CasinoGame(Player player) {
        this.player = player;
    }

    public void start() {
        System.out.println("Welcome to the Casino Number Guessing game " + player.getName() + "!");
        boolean keepPlaying = true;
        // Loop: keep playing while the player has the money and wants to continue
        while (keepPlaying && player.getBalance() > 0) {
            System.out.printf("%nCurrent Balance: $%.2f%n", player.getBalance());
        }
    }

    private Main.Difficulty chooseDifficulty() {
        while (true) {
            System.out.println("Choose difficulty: 1) Easy (2x)  2) Medium (5x)  3) Hard (10x)");
            System.out.print("Enter choice (1-3): ");
            int choice = scanner.nextInt();

            // Conditional: map input to Difficulty
            switch (choice) {
                case 1: return Main.Difficulty.EASY;
                case 2: return Main.Difficulty.MEDIUM;
                case 3: return Main.Difficulty.HARD;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private double getValidBet() {
        while (true) {
            System.out.print("Enter your bet amount: ");
            double bet = scanner.nextDouble();

            if (bet > 0 && bet <= player.getBalance()) {
                return bet;
            }
            System.out.println("Invalid bet. Must be between $1 and $" + player.getBalance());
        }
    }

    private void playRound(Main.Difficulty difficulty, double bet) {
        player.deductBet(bet);
        int secretNumber = random.nextInt(difficulty.getMaxNumber()) + 1;

        System.out.println("Guess a number between 1 and " + difficulty.getMaxNumber()
                + " (Attempts: " + difficulty.getMaxAttempts() + ")");

        // Loop: allow limited guesses
        for (int attempt = 1; attempt <= difficulty.getMaxAttempts(); attempt++) {
            System.out.print("Attempt " + attempt + ": ");
            int guess = scanner.nextInt();

            if (guess == secretNumber) {
                double prize = bet * difficulty.getPrizeMultiplier();
                player.addWinnings(prize);
                System.out.printf("Correct! You won $%.2f!%n", prize);
                return;
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }

        System.out.println("Out of attempts! The number was: " + secretNumber);
    }
}
