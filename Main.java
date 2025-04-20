/********************************************
*	AUTHORS: Mya Baxter, Alex Anderson, Janelle Yambao
* COLLABORATORS: N/A
*	LAST MODIFIED:	APRIL 19 2025
********************************************/

/********************************************
*	Word Scramble Game
*********************************************
*	PROGRAM DESCRIPTION:
*	This project is a word scramble game where the user must guess the correct
* word from a jumbled version. This game uses an array, a loop, and conditionals
* to handle the gameplay(user input), track attempts, and provide interactive feedback 
* after each guess.
*********************************************
*	ALGORITHM:
* 1. DECLARE variables: currentWord, guessedCorrectly, attempt, wordIndex
* 2. INITIALIZE variables as needed
* 3. OUTPUT welcome message
* 4. FOR each word in wordList
*   a. SCRAMBLE the word
*   b. RESET attempt and guessedCorrectly
*   c. WHILE not guessedCorrectly AND attempt < MAX_ATTEMPTS
*     i.   OUTPUT scrambled word
*     ii.  GET user guess
*     iii. IF guess is correct, SET guessedCorrectly = true
*          ELSE increment attempt and display message
*   d. OUTPUT result message
*   e. ADD spacing line
* 5. OUTPUT goodbye message
* 6. OUTPUT final score
*********************************************
*	STATIC METHODS:
* + main(args : String[]) : void
* + printWelcome() : void
* + scrambleWord(originalWord : String) : String
*********************************************
*	ALL IMPORTED PACKAGES NEEDED AND PURPOSE:
 *	Not used for UD1
*	java.util.Scanner - used in Utility.Belt for collecting users input
*********************************************/

// <IMPORTS GO HERE - Not used for UD1>

public class Main 
{

  /***** CONSTANT SECTION *****/
  public static final int MAX_ATTEMPTS = 3;

    public static String[] wordList = {"java", "method", "array", "loop", "string", "computer", "system"};

  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
    String currentWord; // shows the current word being scrambled 
    boolean guessedCorrectly; // to track if the guess was correct
    int attempt; // counts the number of attempts made
    int wordIndex; // tracks the current word index from word list
    int score; // tracks the number of correct answers 

    /***** INITIALIZATION SECTION *****/
    currentWord = "";
    guessedCorrectly = false;
    attempt = 0;
    wordIndex = 0;
    score = 0;

    /***** INTRO SECTION *****/
    printWelcome();

    /***** GAME LOOP SECTION (our added section) *****/
    /**
     *  FOR each word in wordList
     *    SET attempt = 0, guessCorrectly = false
     *    SCRAMBLE the word
     * 
     *    WHILE not guessedCorrectly AND attempt < MAX_ATTEMPTS
     *      OUTPUT scrambled word
     *      INPUT user guess
     * 
     *      IF guess is correct THEN
     *        SET guessedCorrectly = true
     *      ELSE
     *        INCREMENT attempt
     *        IF out of attempts THEN
     *          OUTPUT correct word
     *    END WHILE
     * 
     *    OUTPUT result message
     *    OUTPUT spacing line
     *  END FOR
     * 
     *  OUTPUT "Thanks for playing!" message
     */
    
    for (wordIndex = 0; wordIndex < wordList.length; wordIndex++) 
    {
      currentWord = wordList[wordIndex];
      String scrambledWord = scrambleWord(currentWord);
      
      attempt = 0;
      guessedCorrectly = false;

      while (!guessedCorrectly && attempt < MAX_ATTEMPTS)
      {
        System.out.println("Scrambled Word: " + scrambledWord.toUpperCase());
        System.out.println("Guess the word");

    /***** INPUT SECTION *****/
    String userGuess = UtilityBelt.readString("Enter your guess: ", 1, currentWord.length());
    
    /***** PROCESSING SECTION *****/
    if (userGuess.equalsIgnoreCase(currentWord))
    {
      guessedCorrectly = true; // Stop the loop for the current word
      System.out.println("Correct! 🎉");
      score++;
    }
    else
    {
      attempt++;  // Increment the attempt count
      if (attempt < MAX_ATTEMPTS)
      {
        System.out.println("Incorrect! Try again. You have " + (MAX_ATTEMPTS - attempt) + " attempts left.");
      } 
      else 
      {
        System.out.println("Sorry, you've run out of attempts! The word was: " + currentWord);
      }
    }
  }

    /***** OUTPUT SECTION *****/
    if (guessedCorrectly)
    {
      System.out.println("Well done! You've solved the word!");
    } 
    else 
    {
      System.out.println("Nice try, but not quite! The word was: " + currentWord);
    }

  // Add a little spacing before moving to the next word or finishing the game
    System.out.println("\n--------------------------------------\n");
    }
    
    System.out.println("Thanks for playing the Word Scramble Game! 🎉");
    System.out.println("You got " + score + " out of " + wordList.length + " correct!");
    
  }
    
  
  /***** STATIC METHODS *****/
  /** Prints the welcome message for the Word Scramble game. 
  *   Displays rules and the number of attempts allowed. */
  public static void printWelcome()
  {
      System.out.println("===========================================");
      System.out.println("    🎉 Welcome to the Word Scramble! 🎉    ");
      System.out.println("===========================================");
      System.out.println("Unscramble the jumbled word to win!");
      System.out.println("You’ll have " + MAX_ATTEMPTS + " chances per word.");
      System.out.println("Type your guess and press Enter.");
      System.out.println("Good luck!\n");
  }
     /** Randomly scrambles the letters of a given word.
     * 
     *  @param originalWord the word to be scrambled
     *  @return a new string with the letters shuffled */
    public static String scrambleWord(String originalWord)
    {
        // Convert to char array
        char[] letters = originalWord.toCharArray();

        // Swap letters randomly using a loop
        for (int i = 0; i < letters.length; i++)
        {
            int randomIndex = (int)(Math.random() * letters.length);

            // Swap letters[i] and letters[j]
            char temp = letters[i];
            letters[i] = letters[randomIndex];
            letters[randomIndex] = temp;
        }

        // Return new scrambled word
        return new String(letters);

    }
}