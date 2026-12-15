package switch_assig;

public class s7 
{
	public static void main(String[] args) 
	{
		char grade='A';
		switch(grade)
		{
			case 'A':System.out.println("Excellent");
				    break;
			case 'B':System.out.println("Very good");
				       break;
			case 'C':System.out.println("Good");
			             break;
		         case 'D':System.out.println("Needs improvement");
			             break;
		         case 'E':System.out.println("Fail");
			             break;

			
			default:System.out.println("inavlid input");
			
		}
	}
}


