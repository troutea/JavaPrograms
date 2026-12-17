package org.five9testing;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class CasinoGameTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream capturedOut;

    @BeforeMethod
    public void setUp() {
        originalOut = System.out;
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    @AfterMethod
    public void tearDown() {
        System.setOut(originalOut);
    }

    private CasinoGame createGame(Player player, String input, int fixedSecretNumber) {
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        Random fixedRandom = new Random() {
            @Override
            public int nextInt(int bound) {
                return fixedSecretNumber - 1;
            }
        };
        return new CasinoGame(player, scanner, fixedRandom);
    }

    @Test(description = "Winning on EASY awards 2x bet")
    public void testWinOnEasyDifficulty() {
        Player player = new Player("Alice", 100.0);
        // Difficulty 1 (EASY), bet 20, guess 7 (matches secret 7), quit (n)
        CasinoGame game = createGame(player, "1\n20\n7\nn\n", 7);

        game.start();

        // 100 - 20 + (20 * 2) = 120
        Assert.assertEquals(player.getBalance(), 120.0, 0.001);
        Assert.assertTrue(capturedOut.toString().contains("Correct! You won $40.00!"));
    }

    @Test(description = "Winning on MEDIUM awards 5x bet")
    public void testWinOnMediumDifficulty() {
        Player player = new Player("Bob", 100.0);
        // Difficulty 2 (MEDIUM), bet 10, guess 25 (matches secret 25), quit (n)
        CasinoGame game = createGame(player, "2\n10\n25\nn\n", 25);

        game.start();

        // 100 - 10 + (10 * 5) = 140
        Assert.assertEquals(player.getBalance(), 140.0, 0.001);
    }

    @Test(description = "Winning on HARD awards 10x bet")
    public void testWinOnHardDifficulty() {
        Player player = new Player("Charlie", 100.0);
        // Difficulty 3 (HARD), bet 10, guess 88 (matches secret 88), quit (n)
        CasinoGame game = createGame(player, "3\n10\n88\nn\n", 88);

        game.start();

        // 100 - 10 + (10 * 10) = 190
        Assert.assertEquals(player.getBalance(), 190.0, 0.001);
    }

    @Test(description = "Too low and Too high hints are shown before winning guess")
    public void testHintsBeforeWinningGuess() {
        Player player = new Player("Dana", 100.0);
        // EASY: secret 5; guesses 2 (low), 9 (high), 5 (correct), quit (n)
        CasinoGame game = createGame(player, "1\n10\n2\n9\n5\nn\n", 5);

        game.start();

        String output = capturedOut.toString();
        Assert.assertTrue(output.contains("Too low!"));
        Assert.assertTrue(output.contains("Too high!"));
        Assert.assertEquals(player.getBalance(), 110.0, 0.001);
    }

    @Test(description = "Losing all attempts deducts bet and ends game when balance reaches zero")
    public void testLossAndGameOverWhenOutOfMoney() {
        Player player = new Player("Eve", 50.0);
        // HARD (3 attempts), bet all 50, three wrong guesses (1, 2, 3) when secret is 99
        CasinoGame game = createGame(player, "3\n50\n1\n2\n3\n", 99);

        game.start();

        Assert.assertEquals(player.getBalance(), 0.0, 0.001);
        String output = capturedOut.toString();
        Assert.assertTrue(output.contains("Out of attempts! The number was: 99"));
        Assert.assertTrue(output.contains("You are out of money! Game over."));
    }

    @Test(description = "Invalid difficulty and invalid bets prompt user to retry")
    public void testInvalidDifficultyAndBetRetry() {
        Player player = new Player("Frank", 50.0);
        // Difficulty: 9 (invalid), 1 (EASY); Bet: -5 (invalid), 100 (over balance), 10 (valid); Guess: 4; Quit: n
        CasinoGame game = createGame(player, "9\n1\n-5\n100\n10\n4\nn\n", 4);

        game.start();

        String output = capturedOut.toString();
        Assert.assertTrue(output.contains("Invalid choice. Try again."));
        Assert.assertTrue(output.contains("Invalid bet."));
        Assert.assertEquals(player.getBalance(), 60.0, 0.001);
    }

    @Test(description = "Player can play multiple rounds before quitting")
    public void testMultipleRounds() {
        Player player = new Player("Grace", 100.0);
        // Round 1: EASY, bet 20, guess 3 (win -> 120), continue (y)
        // Round 2: EASY, bet 20, guess 3 (win -> 140), quit (n)
        CasinoGame game = createGame(player, "1\n20\n3\ny\n1\n20\n3\nn\n", 3);

        game.start();

        Assert.assertEquals(player.getBalance(), 140.0, 0.001);
    }
}
