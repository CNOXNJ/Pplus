package com.csc.fsg.life.dbutils;

import java.util.Random;

/**
 * Class used to generate a unique number.
 */
public class UniqueNumberGenerator {

	private static Random randomNumber = new Random(System.currentTimeMillis());

	/**
	 * Appends key to the unique number.
	 * 
	 * @param key a prefix for the unique number.
	 * @return The randomly generated unique number.
	 */
	public static String getUniqueNumber(String key) {

		return key + getUniqueNumber();
	}

	/**
	 * Appends key to the unique number.
	 * 
	 * @param key a prefix for the unique number.
	 * @param maxNumber maximum integer below which the random number to be
	 *            generated
	 * @return The randomly generated unique number.
	 */
	public static String getUniqueNumber(String key, int maxNumber) {

		return key + getUniqueNumber(maxNumber);
	}

	/**
	 * Generates a unique number.
	 * 
	 * @return the unique number.
	 */
	public static int getUniqueNumber() {

		return Math.abs(randomNumber.nextInt());
	}

	/**
	 * Generates a unique number between 0 and maxNumber.
	 * 
	 * @param maxNumber maximum integer below which the random number to be
	 *            generated
	 * @return the unique number.
	 */
	public static int getUniqueNumber(int maxNumber) {

		return Math.abs(randomNumber.nextInt(maxNumber));
	}
}
