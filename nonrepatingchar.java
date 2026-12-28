package strings;

public class nonrepatingchar {

	public static void main(String[] args) {
		String s = "leetcode";
        for (int i = 0; i < s.length(); i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.println("First Non-Repeating: " + s.charAt(i));
                return;
            }
        }
        System.out.println("No non-repeating character");
	}

}
