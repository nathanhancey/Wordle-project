import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Load words and select random answer
        Words words = new Words();
        Answer answer = new Answer(words);

        System.out.println("Welcome to Wordle Clone!");
        System.out.println("Guess the 5-letter word. You have 5 tries.");

        boolean guessedCorrectly = false;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Guess " + i + ": ");
            String userGuess = scanner.nextLine().trim().toLowerCase();

            // Check valid guess
            if (!words.isValidWord(userGuess)) {
                System.out.println("Invalid word. Try again.");
                i--; // Don’t count invalid guesses
                continue;
            }

            Guess guess = new Guess(answer, userGuess);
            System.out.println(guess.getResult());

            if (userGuess.equals(answer.getAnswer())) {
                System.out.println("🎉 Congratulations! You guessed the word!");
                guessedCorrectly = true;
                break;
            }
        }

        if (!guessedCorrectly) {
            System.out.println("Out of tries! The word was: " + answer.getAnswer());
        }

        scanner.close();
    }
}