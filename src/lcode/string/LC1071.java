package lcode.string;

public class LC1071 {

	public String gcdOfStrings(String str1, String str2) {

		if (str1 == null || str2 == null)
			return "";

		if (str1.length() == 0 || str2.length() == 0)
			return "";

		String shortStr = "";
		String longStr = "";
		if (str1.length() < str2.length()) {
			shortStr = str1;
			longStr = str2;
		} else {
			shortStr = str2;
			longStr = str1;
		}

		String result = "";
		// Loop for sub string of shortStr

		int lenShortStr = shortStr.length();
		int lenLongStr = longStr.length();

		for (int i = 1; i <= lenShortStr; i++) {
			
			String tmp = shortStr.substring(0, i);
			//System.out.println("Going to verify String:  " + tmp);

			if (lenShortStr % i != 0 || lenLongStr % i != 0) {
				//System.out.println("    Skip (cannot %): " + tmp);
				continue;

			} else {
				// Check if this sub string can be repeated and equals to whole String.

				String rptTmpStr = "";

				// Test short String
				for (int j = 1; j <= lenShortStr / tmp.length(); j++) {
					rptTmpStr = rptTmpStr + tmp;
				}

				if (!rptTmpStr.equalsIgnoreCase(shortStr)) {
					//System.out.println("    Skip a repeated String:  " + rptTmpStr);
					continue;

				} else {
					//System.out.println("    this String can be repeated in short String:  " + rptTmpStr);
					rptTmpStr = "";

					for (int j = 1; j <= lenLongStr / tmp.length(); j++) {
						rptTmpStr = rptTmpStr + tmp;
					}

					if (rptTmpStr.equalsIgnoreCase(longStr))
						result = tmp;
				}

			}
		}

		return result;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LC1071 solution = new LC1071();
		//String result = solution.gcdOfStrings("ABCABC", "ABC");
		String result = solution.gcdOfStrings("ABABAB", "ABAB");
		System.out.println("The result is " + result);
		

	}

}
