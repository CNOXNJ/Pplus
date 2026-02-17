package com.conseco.commStmt;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Calendar;

public class RecordParseHelper {
	private static NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();
	private static NumberFormat decimalFormat2 = new DecimalFormat("####0.00");
	private static NumberFormat decimalFormat3 = new DecimalFormat("####0.000");
	private static NumberFormat decimalFormat5 = new DecimalFormat("####0.00000");

	public static long stringParse(String input) {
		long number = 0;

		for (int i = 1; i < input.length(); i++) {
			char c = input.charAt(i);
			if (Character.isDigit(c)) {
				number *= 10;
				number += (new Long(c + "")).longValue();
			}
		}

		if (input.charAt(0) == '-') {
			number *= -1;
		}

		return number;
	}

	public static Calendar parseDate(String stringDate) {
		if (stringDate.trim().equals("")) {
			return null;
		}

		int year = Integer.parseInt(stringDate.substring(0, 4));
		int month = Integer.parseInt(stringDate.substring(4, 6)) - 1;
		int day = Integer.parseInt(stringDate.substring(6));

		Calendar calDate = Calendar.getInstance();
		calDate.set(Calendar.YEAR, year);
		calDate.set(Calendar.MONTH, month);
		calDate.set(Calendar.DAY_OF_MONTH, day);

		return calDate;
	}

	public static String formatDate(Calendar date) {
		StringBuffer sb = new StringBuffer();
		int month = date.get(Calendar.MONTH) + 1;
		if (month < 10) {
			sb.append("0");
		}
		sb.append(month);
		sb.append("/");

		int day = date.get(Calendar.DAY_OF_MONTH);
		if (day < 10) {
			sb.append("0");
		}
		sb.append(day);
		sb.append("/");

		sb.append(date.get(Calendar.YEAR));
		return sb.toString();
	}

	public static String formatCurrency(long amount) {
		BigDecimal amountD = (new BigDecimal(amount)).movePointLeft(2); 
		return currencyFormat.format(amountD);
	}

	public static String padDecimal(long amount, int digits) {
		BigDecimal amountD = (new BigDecimal(amount)).movePointLeft(digits); 
		if (digits == 2) {
			return decimalFormat2.format(amountD);
		}
		if (digits == 3) {
			return decimalFormat3.format(amountD);
		}
		if (digits == 5) {
			return decimalFormat5.format(amountD);
		}
		return amountD.toString();
	}
}
