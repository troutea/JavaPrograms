
package org.five9testing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Launching Casino Number Guessing Game");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter starting deposit ($): ");
        double deposit = scanner.nextDouble();

        Player player = new Player(name, deposit);
        CasinoGame game = new CasinoGame(player);
        game.start();

        scanner.close();
    }
}
