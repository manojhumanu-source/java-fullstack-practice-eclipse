package mockquestions;

public class special {
	public static void main(String[] args) {
		String s="@#$##$%%^^";
	
		if((s.replaceAll("[^a-z0-9A-Z]", "")).length()==0){
			System.out.println("only special char");
		}
		else {
			System.out.println("not only special chars");
		}
	}

}
