package switch_assig;

public class s4 
{
	public static void main(String[] args) 
	{
		String signal="yellow";
		switch(signal)
		{
			case "red":System.out.println("stop");
				    break;
			case "yellow":System.out.println("slow down and prepare to stop");
				       break;
			case "green":System.out.println("go");
			             break;
			
			default:System.out.println("inavlid input");
			
		}
	}
}


