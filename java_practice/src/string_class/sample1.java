package string_class;

public class sample1 {
	public static void main(String[] args) {
		String s1="hello";
		String s2="hello";
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		String s3=new String("hii");
		String s4=new String("hii");
		System.out.println(s3==s4);
		System.out.println(s3.equals(s4));
		
		
		String s6="goodmorning";
		String s7="good";
		s7=s7+"morning";
		System.out.println(s6==s7);
		System.out.println(s6.equals(s7));
	}

}
