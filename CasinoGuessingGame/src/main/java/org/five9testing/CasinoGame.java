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
    }

}
