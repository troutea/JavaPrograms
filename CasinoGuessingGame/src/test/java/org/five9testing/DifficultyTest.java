package org.five9testing;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DifficultyTest {

    @Test(description = "Enum defines exactly three difficulty levels")
    public void testDifficultyCount() {
        Assert.assertEquals(Difficulty.values().length, 3);
    }

    @Test(description = "EASY has range 1-10, 5 attempts, and 2x prize multiplier")
    public void testEasyValues() {
        Assert.assertEquals(Difficulty.EASY.getMaxNumber(), 10);
        Assert.assertEquals(Difficulty.EASY.getMaxAttempts(), 5);
        Assert.assertEquals(Difficulty.EASY.getPrizeMultiplier(), 2);
    }

    @Test(description = "MEDIUM has range 1-50, 5 attempts, and 5x prize multiplier")
    public void testMediumValues() {
        Assert.assertEquals(Difficulty.MEDIUM.getMaxNumber(), 50);
        Assert.assertEquals(Difficulty.MEDIUM.getMaxAttempts(), 5);
        Assert.assertEquals(Difficulty.MEDIUM.getPrizeMultiplier(), 5);
    }

    @Test(description = "HARD has range 1-100, 3 attempts, and 10x prize multiplier")
    public void testHardValues() {
        Assert.assertEquals(Difficulty.HARD.getMaxNumber(), 100);
        Assert.assertEquals(Difficulty.HARD.getMaxAttempts(), 3);
        Assert.assertEquals(Difficulty.HARD.getPrizeMultiplier(), 10);
    }
}
