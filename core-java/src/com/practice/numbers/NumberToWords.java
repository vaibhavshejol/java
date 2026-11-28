package com.practice.numbers;

public class NumberToWords {

	private static final String[] BELOW_TWENTY = { "", "one", "two", "three", "four", "five", "six", "seven", "eight",
			"nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen",
			"nineteen" };

	private static final String[] TENS = { "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty",
			"ninety" };

	private static final String[] THOUSANDS = { "", "thousand", "million", "billion" };

	public static String convert(long number) {

		if (number == 0) {
			return "zero only";
		}

		if (number < 0 || number > 999_999_999_999L) {
			throw new IllegalArgumentException("Number must be between 0 and 999,999,999,999");
		}

		StringBuilder result = new StringBuilder();
		int group = 0;

		while (number > 0) {

			int part = (int) (number % 1000);

			if (part != 0) {

				String words = convertBelowThousand(part);

				if (!THOUSANDS[group].isEmpty()) {
					words += " " + THOUSANDS[group];
				}

				if (result.length() == 0) {
					result.insert(0, words);
				} else {
					result.insert(0, words + " ");
				}
			}

			number /= 1000;
			group++;
		}

		return result + " only";
	}

	private static String convertBelowThousand(int number) {

		StringBuilder words = new StringBuilder();

		if (number >= 100) {
			words.append(BELOW_TWENTY[number / 100]).append(" hundred");

			number %= 100;

			if (number > 0) {
				words.append(" ");
			}
		}

		if (number >= 20) {
			words.append(TENS[number / 10]);

			number %= 10;

			if (number > 0) {
				words.append("-").append(BELOW_TWENTY[number]);
			}
		} else if (number > 0) {
			words.append(BELOW_TWENTY[number]);
		}

		return words.toString();
	}

	public static void main(String[] args) {

		double[] numbers = { 1234.0, 100, 999, 1000, 12345, 1000000, 123456789, 999999999999.0 };

		for (double number : numbers) {

			if (number != Math.floor(number)) {
				System.out.println("Decimal numbers are not supported");
				continue;
			}

			System.out.println(number + " = " + convert((long) number));
		}

	}

}
