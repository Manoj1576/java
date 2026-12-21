package strings;

public class functions {

	public static void main(String[] args) {
		String s="hello";
		String s1="Hello";
		System.out.println(s1.length());
        System.out.println(s1.charAt(0));
        System.out.println(s1.substring(1,3));
        System.out.println(s1.equals(s));
        System.out.println(s1.equalsIgnoreCase(s));
        System.out.println(s1.compareTo(s));
        System.out.println(s1.toUpperCase());
        System.out.println(s1.contains("11"));
        System.out.println(s1.replace('e', 'i'));
        System.out.println(s1.indexOf('l'));
        System.out.println(s1.lastIndexOf('l'));
        System.out.println(s1.startsWith(s1));
        System.out.println(s1.endsWith(s));
	}

}
