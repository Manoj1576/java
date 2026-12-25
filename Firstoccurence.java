package array;

public class Firstoccurence {
	public static void main(String[] args) {
		String haystack = "sadbutsad";
        String needle = "sad";
        boolean b = haystack.contains(needle);
        if (b == true) {
            System.out.println("Index: " + haystack.indexOf(needle));
        }
        else {
            System.out.println(-1);
	}

}
}
