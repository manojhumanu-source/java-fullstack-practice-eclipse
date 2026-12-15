package reverse;

public class rev3 {
		static void rev(String s)
		{
			String res="";
			for(int i=s.length()-1;i>=0;i--)
			{
				res=res+s.charAt(i);
			}
			System.out.println(res);
		}
		public static void main(String[] args) 
		{
		 rev("java");	
		}
	}



