//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
void main() {
    String word = "Java";
    boolean guessed = false;
    Scanner scanner = new Scanner(System.in);
    int guesses = 5;

    while (!guessed) {
        System.out.println("Welcome to the word guesser");
        System.out.println("Take your guess: _ _ _ _");

        String guess = scanner.next();
        if (Objects.equals(guess, word)) {
            System.out.println("You guessed it lil doekoe");
            guessed = true;
            break;
        }
        else {
            System.out.println("You guessed wrong try again.");
            guesses -= 1;
            if (guesses == 0) {
                System.out.println("You ran out of guesses");
                System.out.println("The word was " + word);
                break;
            }
            System.out.println("You have " + guesses + " guesses remaining.");
        }
    }
}
