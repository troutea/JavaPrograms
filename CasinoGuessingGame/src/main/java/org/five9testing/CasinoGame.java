package org.five9testing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.Scanner;

public class CasinoGame {
    private static final Logger logger = LoggerFactory.getLogger(CasinoGame.class);

    private final Scanner scanner;
    private final Random random;
    private final Player player;

    public CasinoGame(Player player) {
        this(player, new Scanner(System.in), new Random());
    }

    // Package-private constructor for deterministic unit testing
    CasinoGame(Player player, Scanner scanner, Random random) {
        this.player = player;
        this.scanner = scanner;
        this.random = random;
    }

    public void start() {
        logger.info("Starting CasinoGame for player '{}' with balance ${}", player.getName(), player.getBalance());
        System.out.println("Welcome to the Casino Number Guessing Game, " + player.getName() + "!");
        boolean keepPlaying = true;

        // Loop: keep playing while the player has money and wants to continue
        while (keepPlaying && player.getBalance() > 0) {
            System.out.printf("%nCurrent Balance: $%.2f%n", player.getBalance());
            Difficulty difficulty = chooseDifficulty();
            double bet = getValidBet();

            playRound(difficulty, bet);

            if (player.getBalance() <= 0) {
                logger.info("Player '{}' ran out of money", player.getName());
                System.out.println("You are out of money! Game over.");
                break;
            }

            System.out.print("Play another round? (y/n): ");
            keepPlaying = scanner.next().equalsIgnoreCase("y");
        }

        logger.info("Game ended for player '{}' with final balance ${}", player.getName(), player.getBalance());
        System.out.printf("Thanks for playing! Final Balance: $%.2f%n", player.getBalance());
    }

    private Difficulty chooseDifficulty() {
        while (true) {
            System.out.println("Choose difficulty: 1) Easy (2x)  2) Medium (5x)  3) Hard (10x)");
            System.out.print("Enter choice (1-3): ");
            int choice = scanner.nextInt();

            // Conditional: map input to Difficulty
            switch (choice) {
                case 1: return Difficulty.EASY;
                case 2: return Difficulty.MEDIUM;
                case 3: return Difficulty.HARD;
                default:
                    logger.warn("Invalid difficulty choice entered: {}", choice);
                    System.out.println("Invalid choice. Try again.");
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
            logger.warn("Invalid bet {} for balance {}", bet, player.getBalance());
            System.out.println("Invalid bet. Must be between $1 and $" + player.getBalance());
        }
    }

    private void playRound(Difficulty difficulty, double bet) {
        player.deductBet(bet);
        int secretNumber = random.nextInt(difficulty.getMaxNumber()) + 1;
        logger.debug("Round started: difficulty={}, bet={}, secretNumber={}", difficulty, bet, secretNumber);

        System.out.println("Guess a number between 1 and " + difficulty.getMaxNumber()
                + " (Attempts: " + difficulty.getMaxAttempts() + ")");

        // Loop: allow limited guesses
        for (int attempt = 1; attempt <= difficulty.getMaxAttempts(); attempt++) {
            System.out.print("Attempt " + attempt + ": ");
            int guess = scanner.nextInt();

            if (guess == secretNumber) {
                double prize = bet * difficulty.getPrizeMultiplier();
                player.addWinnings(prize);
                logger.info("Player '{}' won ${} on attempt {}", player.getName(), prize, attempt);
                System.out.printf("Correct! You won $%.2f!%n", prize);
                return;
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }

        logger.info("Player '{}' lost round; secret number was {}", player.getName(), secretNumber);
        System.out.println("Out of attempts! The number was: " + secretNumber);
    }
}
