package lcode.string;

public class LC1768 {
	public String mergeAlternately(String word1, String word2) {
		int len1 = word1.length();
		int len2 = word2.length();

		int len = Math.max(len1, len2);

		StringBuffer result = new StringBuffer();

		// Pay attention to index out of range.
		for (int i = 0; i < len; i++) {
			String c1 = "";
			String c2 = "";
			if (i < len1)
				c1 = word1.substring(i, i + 1);
			if (i < len2)
				c2 = word2.substring(i, i + 1);

			result.append(c1);
			result.append(c2);
		}

		return result.toString();
	}

	public String mergeAlternately2(String word1, String word2) {
		int len1 = word1.length();
		int len2 = word2.length();

		char[] word1Array = word1.toCharArray();
		char[] word2Array = word2.toCharArray();

		int lenMin = Math.min(len1, len2);

		char[] result = new char[len1 + len2];

		for (int i = 0; i < lenMin; i++) {
			if (i < len1)
				result[i * 2] = word1Array[i];
			if (i < len2)
				result[i * 2 + 1] = word2Array[i];
		}

		// Copy the rest
		int restStart = lenMin * 2;
		if (len1 < len2) {
			for (int j = lenMin; j < len2; j++) {
				result[restStart] = word2Array[j];
				restStart++;
			}
		} else {
			for (int j = lenMin; j < len1; j++) {
				result[restStart] = word1Array[j];
				restStart++;
			}
		}
		return new String(result);
	}

	public static void main(String[] args) {

		LC1768 solution = new LC1768();

		String result = solution.mergeAlternately("abc", "efghijk");
		String result2 = solution.mergeAlternately2("abcdf", "opq");
		System.out.println(result);
		System.out.println(result2);

	}

}