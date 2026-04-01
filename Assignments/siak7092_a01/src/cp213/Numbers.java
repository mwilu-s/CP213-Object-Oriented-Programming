package cp213;

/**
 * @author Mwilu Siakachoma 169107092
 * @version 2025-09-07
 */
public class Numbers {

    /**
     * Determines closest value of two values to a target value.
     *
     * @param target the target value
     * @param v1     first comparison value
     * @param v2     second comparison value
     * @return one of {@code v1} or {@code v2} that is closest to {@code target},
     *         {@code v1} is the value chosen if {@code v1} and {@code v2} are an
     *         equal distance from {@code target}
     */
    public static double closest(final double target, final double v1, final double v2) {

	// your code here
	double closest = 0;

	if (v1 < target && v2 < target) {
	    if (v1 < v2) {
		closest = v2;
	    } else {
		closest = v1;
	    }
	} else if (v1 > target && v2 > target) {
	    if (v1 < v2) {
		closest = v1;
	    } else {
		closest = v2;
	    }
	} else if (v1 == v2) {
	    closest = v1;
	} else {
	    double diff = 0;
	    double diff2 = 0;
	    if (v1 < v2) {
		diff = target - v1;
		diff2 = v2 - target;

		if (diff > diff2) {
		    closest = v2;
		} else {
		    closest = v1;
		}
	    } else {
		diff = target - v2;
		diff2 = v1 - target;

		if (diff > diff2) {
		    closest = v1;
		} else {
		    closest = v2;
		}
	    }
	}

	return closest;
    }

    /**
     * Determines if {@code n} is a prime number. Prime numbers are whole numbers
     * greater than 1, that have only two factors - 1 and the number itself. Prime
     * numbers are divisible only by the number 1 or itself.
     *
     * @param n an integer
     * @return {@code true} if n is prime, {@code false} otherwise
     */
    public static boolean isPrime(final int n) {
	boolean prime = true;
	int num = 0;
	// your code here
	if (n > 1) {

	    for (int i = 1; i <= n; i++) {
		if (n % i == 0) {
		    num++;
		}
	    }

	    if (num > 2) {

		prime = false;
	    }

	} else {
	    prime = false;
	}

	return prime;
    }

    /**
     * Sums and returns the total of a partial harmonic series. This series is the
     * sum of all terms 1/i, where i ranges from 1 to {@code n} (inclusive). Ex:
     *
     * <pre>
     * n = 3: sum = 1/1 + 1/2 + 1/3 = 1.8333333333333333
     * </pre>
     *
     * @param n an integer
     * @return sum of partial harmonic series from 1 to {@code n}
     */
    public static double sumPartialHarmonic(final int n) {

	// your code here
	double sum = 0;

	for (int i = 1; i <= n; i++) {
	    sum += 1.0 / i;
	}

	return sum;
    }

}
