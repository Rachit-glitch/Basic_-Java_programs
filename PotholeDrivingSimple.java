// Homework 03: Pothole Driving
// Author: Rachit Sanjel

import java.util.Random;
import java.util.Scanner;

public class PotholeDrivingSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        boolean playAgain = true;

        while (playAgain) {
            // --- Create board ---
            char[][] board = new char[10][10];   
            for (int r = 0; r < 10; r++) {
                for (int c = 0; c < 10; c++) {
                    board[r][c] = '_';
                }
            }

            // car and home positions
            int carR = 0, carC = 0;
            int homeR = 9, homeC = 9;

            // place potholes (hidden, not shown on board)
            int[][] potholes = new int[5][2];
            int placed = 0;
            while (placed < 5) {
                int r = rand.nextInt(10);
                int c = rand.nextInt(10);

                if ((r == 0 && c == 0) || (r == 9 && c == 9)) {
                    continue; // avoid car and home
                }

                boolean duplicate = false;
                for (int i = 0; i < placed; i++) {
                    if (potholes[i][0] == r && potholes[i][1] == c) {
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                    potholes[placed][0] = r;
                    potholes[placed][1] = c;
                    placed++;
                }
            }

            boolean gameOver = false;

            // --- Game loop ---
            while (!gameOver) {
                // draw board
                for (int r = 0; r < 10; r++) {
                    for (int c = 0; c < 10; c++) {
                        if (r == carR && c == carC) {
                            System.out.print('X');
                        } else if (r == homeR && c == homeC) {
                            System.out.print('^');
                        } else {
                            System.out.print(board[r][c]);
                        }
                    }
                    System.out.println();
                }

                // input
                System.out.println("\nEnter -1, 0, or 1 in the X (or 9 to quit): ");
                int dx = sc.nextInt();
                if (dx == 9) {
                    System.out.println("Goodbye!");
                    gameOver = true;
                    break;
                }
                System.out.println("Enter -1, 0, or 1 in the Y: ");
                int dy = sc.nextInt();
                if (dy == 9) {
                    System.out.println("Goodbye!");
                    gameOver = true;
                    break;
                }

                if ((dx < -1 || dx > 1) || (dy < -1 || dy > 1) || (dx == 0 && dy == 0)) {
                    System.out.println("Invalid input. Your car does not move.");
                    continue;
                }

                int nr = carR + dy;
                int nc = carC + dx;
                if (nr < 0 || nr > 9 || nc < 0 || nc > 9) {
                    System.out.println("Out of bounds! Your car does not move.");
                    continue;
                }

                carR = nr;
                carC = nc;

                // check pothole
                boolean hitPothole = false;
                for (int i = 0; i < 5; i++) {
                    if (carR == potholes[i][0] && carC == potholes[i][1]) {
                        hitPothole = true;
                        break;
                    }
                }
                if (hitPothole) {
                    System.out.println("\nOH NO! POTHOLE!");
                    gameOver = true;
                } else if (carR == homeR && carC == homeC) {
                    System.out.println("\nYou made it home safely! You win!");
                    gameOver = true;
                }
            }

            // replay?
            System.out.println("\nWould you like to play again? (yes/no): ");
            String ans = sc.next();
            if (ans.equalsIgnoreCase("no")) {
                playAgain = false;
                System.out.println("Goodbye!");
            }
        }

        sc.close();
    }
}
