package switch_assig;

public class s3 
{
	public static void main(String[] args) 
	{
		String month="novemeber";
		switch(month)
		{
			case "januaury" :
			case "december":
			case "february":System.out.println("winter");
							break;

			case "march" :
			case "april" :
			case "may":System.out.println("summer");
						break;

			case "june" :
			case "july" :
			case "august" :
			case "september":System.out.println("monsoon");
							 break;

			case "october":
			case "novemeber":System.out.println("post monoson");
							break;

			default:System.out.println("inavlid input");
			
		}
	}
}


