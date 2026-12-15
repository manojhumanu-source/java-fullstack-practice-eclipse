package palindromeassisep;

public class main11 {

		static boolean ispal(String s) {
			char[] ch=s.toCharArray();
			int i=0,j=ch.length-1;
			while(i<j) {
				if(ch[i]==ch[j]) {
					i++;
					j--;
				}
				else
					return false;
			}
			return true;
		}
		public static void main(String[] args) {
			String s="java level madam racecar";
			String[] x=s.split(" ");
			for(int i=x.length-1;i>=0;i--) {
				if(ispal(x[i])) {
					System.out.print(x[i]+" ");
					break;
				}
			}
			
		}//find last palindrome word
	}

