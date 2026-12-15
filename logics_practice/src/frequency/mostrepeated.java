package frequency;

public class mostrepeated {
	public static void main(String[] args) {
		String s="aabbcddddnnn";
		int[] arr=new int[127];
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			arr[ch]++;
	}
		int n=0;
		int m=0;
		for(int i=0;i<arr.length;i++)
			if(arr[i]!=0) {
				if(arr[i]>=n) {
					n=arr[i];
					m=i;
				}
			}
		for(int i=0;i<arr.length;i++) {
			
				if(arr[i]==n) {
		System.out.println("most repeated charecter is "+ (char)i+" "+n);
	}
}}
}



