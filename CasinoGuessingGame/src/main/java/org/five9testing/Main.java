
package org.five9testing;

public class Main {

    public enum Difficulty {
        EASY(10, 5, 2),     // Guess 1-10, 5 tries, 2x prize
        MEDIUM(50, 5, 5),   // Guess 1-50, 5 tries, 5x prize
        HARD(100, 3, 10);   // Guess 1-100, 3 tries, 10x prize

        private final int maxNumber;
        private final int maxAttempts;
        private final int prizeMultiplier;

        Difficulty(int maxNumber, int maxAttempts, int prizeMultiplier) {
            this.maxNumber = maxNumber;
            this.maxAttempts = maxAttempts;
            this.prizeMultiplier = prizeMultiplier;
        }

        public int getMaxNumber() { return maxNumber; }
        public int getMaxAttempts() { return maxAttempts; }
        public int getPrizeMultiplier() { return prizeMultiplier; }
    }


    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}
