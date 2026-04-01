package cp213;

/**
 * @author Mwilu Siakachoma 169107092
 * @version 2025-09-07
 */
public class Cipher {
    // Constants
    public static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final int ALPHA_LENGTH = ALPHA.length();

    /**
     * Encipher a string using a shift cipher. Each letter is replaced by a letter
     * {@code n} letters to the right of the original. Thus for example, all shift
     * values evenly divisible by 26 (the length of the English alphabet) replace a
     * letter with itself. Non-letters are left unchanged.
     *
     * @param string the string to encipher
     * @param n      the number of letters to shift
     * @return the enciphered string in all upper-case
     */
    public static String shift(final String string, final int n) {

	// your code here
	StringBuilder encipher = new StringBuilder();
	int length = string.length();

	if (length == 0 || string == null) {
	    return string;
	}

	for (int i = 0; i < length; i++) {
	    char c = string.charAt(i);

	    if (Character.isLetter(c)) {
		char newC = Character.toUpperCase(c);

		int index = ALPHA.indexOf(newC);
		int index2 = (index + n) % ALPHA_LENGTH;

		if (index2 < 0) {
		    index2 += ALPHA_LENGTH;
		}

		char movedC = ALPHA.charAt(index2);
		encipher.append(movedC);

	    } else {
		encipher.append(c);
	    }

	}

	return encipher.toString();
    }

    /**
     * Encipher a string using the letter positions in ciphertext. Each letter is
     * replaced by the letter in the same ordinal position in the ciphertext.
     * Non-letters are left unchanged. Ex:
     *
     * <pre>
    Alphabet:   ABCDEFGHIJKLMNOPQRSTUVWXYZ
    Ciphertext: AVIBROWNZCEFGHJKLMPQSTUXYD
     * </pre>
     *
     * A is replaced by A, B by V, C by I, D by B, E by R, and so on. Non-letters
     * are ignored.
     *
     * @param string     string to encipher
     * @param ciphertext ciphertext alphabet
     * @return the enciphered string in all upper-case
     */
    public static String substitute(final String string, final String ciphertext) {

	// your code here
	StringBuilder encipher = new StringBuilder();
	int length = string.length();

	if (length == 0 || string == null) {
	    return string;
	}

	for (int i = 0; i < length; i++) {
	    char c = string.charAt(i);

	    if (Character.isLetter(c)) {
		char newC = Character.toUpperCase(c);
		int index = ALPHA.indexOf(newC);
		if (index != -1) {
		    char c2 = ciphertext.charAt(index);
		    encipher.append(Character.toUpperCase(c2));
		}
	    } else {
		encipher.append(c);
	    }
	}

	return encipher.toString();
    }

}
