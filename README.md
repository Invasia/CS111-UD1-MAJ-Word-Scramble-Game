# Unit 2 Programming Project #

## Team Members
- **Mya**: Created String array word list; Handled declaration section; Created JavaDoc for `printWelcome()`; Edited program description; Edited static methods UML list.
- **Janelle**: Drafted a method outline to scramble a word; Edited initialization section; Edited game loop's pseudocode; Edited algorithm documentation.
- **Alex**: Wrote game intro method and basic loop pseudocode; Wrote the start of the `for` loop and `while` loop (nested inside the `for` loop); Created JavaDoc for `scrambleWord()`; Wrote README.

## Program Overview: ##
The Word Scramble Game challenges users to unscramble a series of jumbled words drawn from a predefined list. Each word is scrambled randomly, and the player has a limited number of attempts to guess the correct word before moving on to the next one.

## Features: ##
- **Scramble Words:** Randomly shuffles the letters of each word using `scrambleWord(String originalWord)`
- **Limited Attempts:** Enforces a maximum of `MAX_ATTEMPTS = 3` guesses per word
- **Case‑Insensitive Guessing:** Compares user input to the original word using `equalsIgnoreCase(...)`
- **User Input Validation:** Reads and validates each guess with `UtilityBelt.readString("Enter your guess: ", 1, currentWord.length())`
- **Styled Output:** Displays a welcome banner and feedback messages via `printWelcome()`

## Program Flow: ##
1. **Welcome:** Display the game title, rules, and number of attempts in `printWelcome()`.
2. **Word Loop:** For each entry in the `wordList` array (e.g., `"java", "method", "array", …`):
   1. Scramble the word.
   2. Show the scrambled (uppercase) word and prompt for a guess.
   3. Allow up to three attempts, providing feedback after each guess.
   4. Reveal the correct word if the player runs out of attempts or congratulate them if they succeed.
   5. Print a separator before moving to the next word.
3. **Conclusion:** After all words have been attempted, print “Thanks for playing the Word Scramble Game! 🎉”.

## Key Algorithms: ##
- **Shuffle Algorithm:** Converts the original word to a `char` array and swaps each character with one at a random index (`Math.random()`).
- **Welcome Display:** Prints a centered banner and instructions, leveraging `System.out.printf` in `printWelcome()`.
- **Input Loop:** Uses a `while` loop controlled by a boolean flag and `MAX_ATTEMPTS` to manage guess attempts.
- **Validation:** Delegates input error checking to the UtilityBelt’s `readString` method to ensure non‑empty, length‑bounded guesses.

## How To Use: ##
1. **Clone the repository.**
2. **Compile the sources:**
   ```bash
   javac Main.java UtilityBelt.java
   ```
3. **Run the game:**
   ```bash
   java Main
   ```
4. **Follow on‑screen prompts** to unscramble words and enjoy the game!

## Resources: ##
- **From class:**
  - OLI Modules 1-10
  - Labs 10-15
