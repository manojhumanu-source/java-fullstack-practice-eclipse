package frequency;

public class anagram {
	public static void main(String[] args) {
		String s="race";
		String s1="care";
		int[] arr=new int[127];
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			arr[ch]++;
	}
		for(int i=0;i<s1.length();i++) {
			char ch=s.charAt(i);
			arr[ch]--;
	}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
			System.out.println("not an anagram");
		return;}
	}
	System.out.println("anagram");	
	}
}