package alphabetsrev;

public class as3 
{
	public static boolean isAlpha(char ch)
	{
		return ch>='A' && ch<='Z';
	}
		public static void main(String[] args)
	{
			String s="c1b2a3";
			char[] ch=s.toCharArray();
			int i=0,j=ch.length-1;
			while(i<j)
		{
				if(isAlpha(ch[i]))
					i++;
		
		else if(isAlpha(ch[j]))
			j--;

		else{
			char temp=ch[i];
			ch[i]=ch[j];
			ch[j]=temp;
			i++;j--;
			}
		}
		System.out.println(new String(ch));
	}
}


