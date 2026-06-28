import javax.swing.JOptionPane;
import java.util.Random;

/**
 * Number Guessing Game (Java)
 * A professional, polished dialogue-based number guessing game using Swing JOptionPane.
 * 
 * Features:
 * - Generates a secret number between 1 and 100.
 * - Restricts attempts to 7 per round.
 * - Provides immediate user feedback (higher/lower) with emojis.
 * - Dynamic scoring: 100 base + 10 bonus per saved attempt on success; -10 penalty on failure.
 * - Tracks across multiple rounds: total rounds, total score, best performance, average attempts.
 * - Comprehensive input validation and session control.
 */
public class NumberGuessingGame {

    // Game Constants
    private static final int RANGE_MIN = 1;
    private static final int RANGE_MAX = 100;
    private static final int MAX_ATTEMPTS = 7;
    private static final int BASE_POINTS = 100;
    private static final int BONUS_POINTS_PER_ATTEMPT = 10;
    private static final int PENALTY_POINTS = -10;

    // Session Statistics
    private static int totalRounds = 0;
    private static int totalScore = 0;
    private static int totalAttempts = 0;
    private static int bestAttempts = Integer.MAX_VALUE;

    public static void main(String[] args) {
        boolean keepRunningApp = true;

        while (keepRunningApp) {
            // Reset statistics for a new gaming session
            totalRounds = 0;
            totalScore = 0;
            totalAttempts = 0;
            bestAttempts = Integer.MAX_VALUE;

            // Welcome & Instruction dialog
            JOptionPane.showMessageDialog(
                null,
                "🎮 Welcome to the Number Guessing Game! 🎮\n\n" +
                "Rules:\n" +
                "1. I will think of a secret number between " + RANGE_MIN + " and " + RANGE_MAX + ".\n" +
                "2. You have a maximum of " + MAX_ATTEMPTS + " attempts to guess it.\n" +
                "3. Points are awarded based on speed:\n" +
                "   - Success: " + BASE_POINTS + " base points + " + BONUS_POINTS_PER_ATTEMPT + " bonus points per saved attempt!\n" +
                "   - Failure: A penalty of " + PENALTY_POINTS + " points.\n\n" +
                "Let's see how high of a score you can achieve! Good luck! 🚀",
                "Number Guessing Game - Start",
                JOptionPane.INFORMATION_MESSAGE
            );

            boolean playMore = true;
            while (playMore) {
                playMore = playRound();
            }

            // Show session summary when the user decides to stop
            showFinalSummary();

            // Ask if they want to play a completely new session
            int startOver = JOptionPane.showConfirmDialog(
                null,
                "Would you like to start a completely new game session? 🔄\n(This will reset all your scores and stats)",
                "Restart Game Session",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (startOver != JOptionPane.YES_OPTION) {
                keepRunningApp = false;
            }
        }

        // Final goodbye message
        JOptionPane.showMessageDialog(
            null,
            "Thank you for playing the Number Guessing Game! 👋\nHave a wonderful day!",
            "Goodbye",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Generates a random integer between RANGE_MIN and RANGE_MAX (inclusive).
     * @return the random secret number
     */
    private static int generateSecretNumber() {
        Random random = new Random();
        return random.nextInt(RANGE_MAX - RANGE_MIN + 1) + RANGE_MIN;
    }

    /**
     * Prompts the user for a guess, validates the input, and handles game quit requests.
     * @param attemptsLeft the remaining number of attempts in the current round
     * @return the valid user guess, or -1 if the user requested to quit
     */
    private static int getUserGuess(int attemptsLeft) {
        while (true) {
            String input = JOptionPane.showInputDialog(
                null,
                "Enter your guess (" + RANGE_MIN + " - " + RANGE_MAX + "):\n" +
                "⏳ Attempts remaining: " + attemptsLeft + "\n\n" +
                "Type 'quit' or click Cancel to exit the game.",
                "Guess the Number",
                JOptionPane.QUESTION_MESSAGE
            );

            // Handle dialog cancellation or quit command
            if (input == null || input.trim().equalsIgnoreCase("quit") || input.trim().equalsIgnoreCase("exit")) {
                return -1;
            }

            try {
                int guess = Integer.parseInt(input.trim());
                if (guess < RANGE_MIN || guess > RANGE_MAX) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Please enter a number within the range of " + RANGE_MIN + " to " + RANGE_MAX + "! ⚠️",
                        "Invalid Guess Range",
                        JOptionPane.WARNING_MESSAGE
                    );
                } else {
                    return guess;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Invalid input! Please enter a valid whole number. ❌",
                    "Input Format Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Compares the user guess with the secret number.
     * @param guess user's guessed number
     * @param secret the actual secret number
     * @return 0 if match, -1 if guess is too low, 1 if guess is too high
     */
    private static int checkGuess(int guess, int secret) {
        if (guess == secret) {
            return 0;
        } else if (guess < secret) {
            return -1;
        } else {
            return 1;
        }
    }

    /**
     * Calculates the score based on the number of attempts and round success.
     * This overload is implemented to support the exact requested signature.
     * @param attemptsUsed number of attempts taken by the user
     * @return the score calculated assuming a successful guess
     */
    private static int calculateScore(int attemptsUsed) {
        return calculateScore(attemptsUsed, true);
    }

    /**
     * Calculates the score based on the number of attempts and round success.
     * @param attemptsUsed number of attempts taken by the user
     * @param success true if the user guessed the number correctly, false otherwise
     * @return the score calculated
     */
    private static int calculateScore(int attemptsUsed, boolean success) {
        if (success) {
            int attemptsSaved = MAX_ATTEMPTS - attemptsUsed;
            return BASE_POINTS + (attemptsSaved * BONUS_POINTS_PER_ATTEMPT);
        } else {
            return PENALTY_POINTS;
        }
    }

    /**
     * Executes a single round of the number guessing game.
     * @return true if the user wants to play another round, false if they want to stop
     */
    private static boolean playRound() {
        int secret = generateSecretNumber();
        int attemptsUsed = 0;
        boolean success = false;

        JOptionPane.showMessageDialog(
            null,
            "🎲 New Round Started! 🎲\n" +
            "I've selected a secret number between " + RANGE_MIN + " and " + RANGE_MAX + ".\n" +
            "Can you guess it in " + MAX_ATTEMPTS + " attempts or less? Let's go!",
            "Round Setup",
            JOptionPane.INFORMATION_MESSAGE
        );

        while (attemptsUsed < MAX_ATTEMPTS) {
            int attemptsLeft = MAX_ATTEMPTS - attemptsUsed;
            int guess = getUserGuess(attemptsLeft);

            // Handle user quit option
            if (guess == -1) {
                int quitConfirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to quit this round? 🥺",
                    "Confirm Quit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (quitConfirm == JOptionPane.YES_OPTION) {
                    return false;
                } else {
                    continue; // Reprompt the user for their guess
                }
            }

            attemptsUsed++;
            int result = checkGuess(guess, secret);

            if (result == 0) {
                success = true;
                break;
            } else if (result < 0) {
                JOptionPane.showMessageDialog(
                    null,
                    "Too LOW! 📈 Try a higher number.\nAttempts remaining: " + (MAX_ATTEMPTS - attemptsUsed),
                    "Hint",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    null,
                    "Too HIGH! 📉 Try a lower number.\nAttempts remaining: " + (MAX_ATTEMPTS - attemptsUsed),
                    "Hint",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        }

        // Update session stats
        totalRounds++;
        int roundScore = calculateScore(attemptsUsed, success);
        totalScore += roundScore;
        totalAttempts += attemptsUsed;

        if (success) {
            if (attemptsUsed < bestAttempts) {
                bestAttempts = attemptsUsed;
            }
            JOptionPane.showMessageDialog(
                null,
                "🎉 Match Found! Congratulations! 🎉\n\n" +
                "Secret Number: " + secret + "\n" +
                "Attempts Used: " + attemptsUsed + " / " + MAX_ATTEMPTS + "\n" +
                "Round Score: " + roundScore + " points ⭐\n" +
                "Total Session Score: " + totalScore + " points 🏆",
                "Victory!",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                "💀 Out of Attempts! 💀\n\n" +
                "The secret number was: " + secret + "\n" +
                "Round Score: " + roundScore + " points\n" +
                "Total Session Score: " + totalScore + " points 🏆",
                "Defeat!",
                JOptionPane.ERROR_MESSAGE
            );
        }

        // Ask for another round
        int nextRoundChoice = JOptionPane.showConfirmDialog(
            null,
            "Would you like to play another round in this session? 🔄",
            "Next Round Selection",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        return nextRoundChoice == JOptionPane.YES_OPTION;
    }

    /**
     * Displays a final summary dialogue box showing the stats of the current game session.
     */
    private static void showFinalSummary() {
        if (totalRounds == 0) {
            JOptionPane.showMessageDialog(
                null,
                "You haven't completed any rounds in this session. 👋",
                "Session Ended",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        double avgAttempts = (double) totalAttempts / totalRounds;
        String bestPerf = (bestAttempts == Integer.MAX_VALUE) ? "N/A" : (bestAttempts + " attempts");

        String summary = "📊 --- GAME SESSION SUMMARY --- 📊\n\n" +
                         "Rounds Played: " + totalRounds + "\n" +
                         "Final Total Score: " + totalScore + " points 🏆\n" +
                         "Average Attempts/Round: " + String.format("%.2f", avgAttempts) + " ⏳\n" +
                         "Best Round Performance: " + bestPerf + " ⭐\n\n" +
                         "Thanks for playing! Superb effort!";

        JOptionPane.showMessageDialog(
            null,
            summary,
            "Final Stats Summary",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
