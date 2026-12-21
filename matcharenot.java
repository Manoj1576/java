package strings;

public class matcharenot {

	public static void main(String[] args) {
		String s = "hello is word";
        String s1 = "word";
        if (s.contains(s1)) {
            System.out.println("Match Found");
        } else {
            System.out.println("Match Not Found");
        }
	}

}
