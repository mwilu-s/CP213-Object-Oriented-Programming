package cp213;

import java.util.Scanner;

/**
 * Class to demonstrate the use of Scanner with a keyboard and File objects.
 *
 * @author Mwilu Siakachoma
 * @version 2025-09-18
 */
public class ScannerTest {

    /**
     * Task 1 Count lines in the scanned file.
     *
     * @param source Scanner to process
     * @return number of lines in scanned file
     */
    public static int countLines(final Scanner source) {
	int count = 0;

	// your code here

	while (source.hasNextLine()) {

	    source.nextLine();
	    count++;
	}

	return count;
    }

    /**
     * Task 2 Count tokens in the scanned object.
     *
     * @param source Scanner to process
     * @return number of tokens in scanned object
     */
    public static int countTokens(final Scanner source) {
	int tokens = 0;

	// your code here

	while (source.hasNext()) {
	    source.next();
	    tokens++;
	}

	return tokens;
    }

    /**
     * Task 3 Ask for and total integers from the keyboard.
     *
     * @param keyboard Scanner to process
     * @return total of positive integers entered from keyboard
     */
    public static int readNumbers(final Scanner keyboard) {
	int total = 0;
	boolean quitErrorCheck = false;

	while (quitErrorCheck == false) {
	    if (keyboard.hasNextInt()) {
		int num = keyboard.nextInt();
		total += num;
	    } else {
		String userInput = keyboard.next();

		if (userInput.equalsIgnoreCase("q")) {
		    quitErrorCheck = true;
		} else {
		    System.out.println("'" + userInput + "' is not an integer or 'q'.");
		}
	    }
	}

	// your code here

	return total;
    }

}
