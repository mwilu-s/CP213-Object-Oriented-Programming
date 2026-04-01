package cp213;

/**
 * @author Mwilu Siakachoma 169107092
 * @version 2025-09-07
 */
public class Strings {
    // Constants
    public static final String VOWELS = "aeiouAEIOU";

    /**
     * Determines if {@code string} is a "palindrome": a word, verse, or sentence
     * (such as "Able was I ere I saw Elba") that reads the same backward or
     * forward. Ignores case, spaces, digits, and punctuation in {@code string}.
     *
     * @param string a string
     * @return {@code true} if {@code string} is a palindrome, {@code false}
     *         otherwise
     */
    public static boolean isPalindrome(final String string) {

	// your code here
	boolean palindrome = false;
	int length = string.length() - 1;
	String temp = "";
	String clean = "";

	for (int i = 0; i <= length; i++) {
	    char c = string.charAt(i);
	    if (Character.isLetter(c)) {
		clean = clean + c;
	    }
	}

	for (int i = length; i >= 0; i--) {
	    char c = string.charAt(i);
	    if (Character.isLetter(c)) {
		temp = temp + c;
	    }
	}

	if (clean.compareToIgnoreCase(temp) == 0) {
	    palindrome = true;
	}

	return palindrome;
    }

    /**
     * Determines if {@code name} is a valid Java variable name. Variables names
     * must start with a letter or an underscore, but cannot be an underscore alone.
     * The rest of the variable name may consist of letters, numbers and
     * underscores.
     *
     * @param name a string to test as a Java variable name
     * @return {@code true} if {@code name} is a valid Java variable name,
     *         {@code false} otherwise
     */
    public static boolean isValid(final String name) {

	// your code here
	boolean validName = true;
	int len = name.length();
	char c = name.charAt(0);

	if (len == 0 || name == "_" || name == null) {
	    validName = false;
	}

	if (c != '_' && !(Character.isLetter(c))) {
	    validName = false;
	}

	for (int i = 1; i < len; i++) {
	    char c2 = name.charAt(i);
	    if (!(Character.isLetterOrDigit(c2)) && c2 != '_') {
		validName = false;
	    }
	}

	return validName;
    }

    /**
     * Converts a word to Pig Latin. The conversion is:
     * <ul>
     * <li>if a word begins with a vowel, add "way" to the end of the word.</li>
     * <li>if the word begins with consonants, move the leading consonants to the
     * end of the word and add "ay" to the end of that. "y" is treated as a
     * consonant if it is the first character in the word, and as a vowel for
     * anywhere else in the word.</li>
     * </ul>
     * Preserve the case of the word - i.e. if the first character of word is
     * upper-case, then the new first character should also be upper case.
     *
     * @param word the string to convert to Pig Latin
     * @return the Pig Latin version of word
     */
    public static String pigLatin(String word) {

	// your code here
	String pigLatin = "";
	int len = word.length();
	char c = word.charAt(0);
	boolean capital = Character.isUpperCase(c);
	String lowerCaseWord = word.toLowerCase();
	int index = -1;

	if (len == 0 || word == null || word == "") {
	    pigLatin = word;
	}

	if (VOWELS.indexOf(c) != -1) {
	    pigLatin += word + "way";
	}

	for (int i = 0; i < len; i++) {
	    char c2 = lowerCaseWord.charAt(i);
	    if (VOWELS.indexOf(c2) != -1 || (i != 0 && c2 == 'y')) {
		index = i;
		break;
	    }
	}

	if (index == -1) {
	    index = len;
	}

	String consonants = lowerCaseWord.substring(0, index);
	String leftover = lowerCaseWord.substring(index);
	pigLatin = leftover + consonants + "ay";

	if (capital && pigLatin.length() > 0) {
	    pigLatin = Character.toUpperCase(pigLatin.charAt(0)) + pigLatin.substring(1);
	}

	return pigLatin;
    }

}
