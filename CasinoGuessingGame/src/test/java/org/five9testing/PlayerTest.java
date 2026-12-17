package org.five9testing;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PlayerTest {

    @Test(description = "Player stores initial name and starting balance")
    public void testInitialState() {
        Player player = new Player("Alice", 100.0);

        Assert.assertEquals(player.getName(), "Alice");
        Assert.assertEquals(player.getBalance(), 100.0, 0.001);
    }

    @Test(description = "deductBet subtracts the bet amount from balance")
    public void testDeductBet() {
        Player player = new Player("Alice", 100.0);
        player.deductBet(25.5);

        Assert.assertEquals(player.getBalance(), 74.5, 0.001);
    }

    @Test(description = "addWinnings adds prize money to balance")
    public void testAddWinnings() {
        Player player = new Player("Alice", 100.0);
        player.addWinnings(50.0);

        Assert.assertEquals(player.getBalance(), 150.0, 0.001);
    }

    @Test(description = "Multiple bets and winnings update balance accurately")
    public void testMultipleTransactions() {
        Player player = new Player("Bob", 200.0);
        player.deductBet(50.0);
        player.addWinnings(100.0);
        player.deductBet(30.0);

        Assert.assertEquals(player.getBalance(), 220.0, 0.001);
    }
}
