package strings;

public class vowelsandconsonent {

	public static void main(String[] args) {
		String s="Kishore is not good boy";
		char[]c=s.toCharArray();
		int vowels=0;
		int consonants=0;
		for(char i:c) {
		if(i=='a'|| i=='e'||i=='i'||i=='o'||i=='u' && i=='A'||i=='E'||i=='I'||i=='O'||i=='U') {
			vowels++;
		}
		else {
			consonants++;
		}
	}
		String s1="";
		for(int i = s.length()-1;i>=0;i--) {
			s1+=c[i];	
		}
		System.out.println(vowels+" "+consonants+" "+s1);
	}
}
