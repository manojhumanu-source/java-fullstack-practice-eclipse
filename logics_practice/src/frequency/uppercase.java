package frequency;

public class uppercase {
	public static void main(String[] args) {
		String s="aaAbbBBBCCcdddDD";
		int[] arr=new int[127];
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A'&& ch<='Z')
			arr[ch]++;
	}
		for(int i=0;i<arr.length;i++)
			if(arr[i]!=0)
			System.out.println((char)i+" "+arr[i]);
	}


}



