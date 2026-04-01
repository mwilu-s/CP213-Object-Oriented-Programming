package cp213;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * @author Mwilu Siakachoma 169107092
 * @version 2025-09-07
 */
public class SerialNumber {

    /**
     * Determines if a string contains all digits.
     *
     * @param string the string to test
     * @return {@code true} if {@code string} is all digits, {@code false} otherwise
     */
    public static boolean allDigits(final String string) {

	// your code here
	boolean digits = true;
	int len = string.length();

	if (len != 0) {
	    for (int i = 0; i < len; i++) {
		char c = string.charAt(i);
		if (!Character.isDigit(c)) {
		    digits = false;
		    break;
		}
	    }
	}

	return digits;
    }

    /**
     * Determines if a string is a good serial number. Good serial numbers are of
     * the form 'SN/nnnn-nnn', where 'n' is a digit.
     *
     * @param sn the serial number to test
     * @return {@code true} if the serial number is valid in form, {@code false}
     *         otherwise.
     */
    public static boolean validSn(final String sn) {

	// your code here
	boolean validSN = true;
	int len = sn.length();

	if (len != 11 || sn.charAt(0) != 'S' || sn.charAt(1) != 'N' || sn.charAt(2) != '/' || sn.charAt(7) != '-') {
	    validSN = false;
	}

	String temp1 = sn.substring(3, 7);
	int lenTemp1 = temp1.length();
	for (int i = 0; i < lenTemp1; i++) {
	    char c = temp1.charAt(i);
	    if (!Character.isDigit(c)) {
		validSN = false;
	    }
	}

	String temp2 = sn.substring(8);
	int lenTemp2 = temp2.length();
	for (int i = 0; i < lenTemp2; i++) {
	    char c = temp2.charAt(i);
	    if (!Character.isDigit(c)) {
		validSN = false;
	    }
	}

	return validSN;
    }

    /**
     * Evaluates serial numbers from a file. Writes valid serial numbers to
     * {@code goodSns}, and invalid serial numbers to {@code badSns}. Each line of
     * {@code fileIn} contains a (possibly valid) serial number.
     *
     * @param fileIn  a file already open for reading
     * @param goodSns a file already open for writing
     * @param badSns  a file already open for writing
     */
    public static void validSnFile(final Scanner fileIn, final PrintStream goodSns, final PrintStream badSns) {

	// your code here
	while (fileIn.hasNextLine()) {
	    String sn = fileIn.nextLine().strip();
	    if (validSn(sn)) {
		goodSns.println(sn);
	    } else {
		badSns.println(sn);
	    }
	}

    }

}
