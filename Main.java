/********************************************
*	AUTHORS:	<your name>
* COLLABORATORS: <name of peer, tutor, instructor>
*	LAST MODIFIED:	APRIL 10 2025
********************************************/

/********************************************
*	Word Scramble Game
*********************************************
*	PROGRAM DESCRIPTION:
*	<1-2 sentences describing overall program>
*********************************************
*	ALGORITHM:
*	<Pseudocode here>
*********************************************
*	STATIC METHODS:
* <UML style list of static methods>
*********************************************
*	ALL IMPORTED PACKAGES NEEDED AND PURPOSE:
 *	Not used for UD1
*	<ex: Scanner= used for console input>
*********************************************/

// <IMPORTS GO HERE - Not used for UD1>

public class Main 
{

  /***** CONSTANT SECTION *****/
  public static final int MAX_ATTEMPTS = 3;

  // Member 1: WORD LIST (Member 1 replace words or add more words, you or we can decide)
    public static String[] wordList = {
        "java", "method", "array", "loop", "string"
    };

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
    printWelcome(); // Member 3; Edit it however you want it to look/output

    /***** GAME LOOP SECTION (our added section) *****/
    // for each word in the wordList:
    //     scramble the word
    //     show it to the user
    //     allow the user to guess (loop until correct or max attempts)
    //     if correct: print “Correct!”
    //     else: print “Try again!”
    // end loop
    // print goodbye message
    
    //for loop
    for (wordIndex = 0; wordIndex < wordList.length; wordIndex++) 
    {
      currentWord = wordList[wordIndex];
      String scrambledWord = scrambleWord(currentWord);
      
      attempt = 0;
      guessedCorrectly = false;

      //while loop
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
      System.out.println("     🎉 Welcome to the Word Scramble! 🎉     ");
      System.out.println("===========================================");
      System.out.println("Unscramble the jumbled word to win!");
      System.out.println("You’ll have " + MAX_ATTEMPTS + " chances per word.");
      System.out.println("Type your guess and press Enter.");
      System.out.println("Good luck!\n");
  }
     /** Randomly scrambles the letters of a given word.
     * 
     *  @param originalWord the word to be scrambled
     *  @return a new string with the letters shuffled  */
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
