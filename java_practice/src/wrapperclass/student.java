package wrapperclass;
import java.util.ArrayList;
public class student {

	String std_name;
	int std_id;
	char sec;
	public student(String std_name, int std_id, char sec) {
		super();
		this.std_name = std_name;
		this.std_id = std_id;
		this.sec = sec;
	}
	
	@Override
	public String toString() {
		return "student [std_name=" + std_name + ", std_id=" + std_id + ", sec=" + sec + "]";
	}

	public static void main(String[] args) {
	 ArrayList<student>l1=new ArrayList<student>();
	 l1.add(new student("abc",101,'a'));
	 l1.add(new student("def",102,'b'));
	 l1.add(new student("abc",103,'c'));
	 
	
	 for(int i=0;i<l1.size();i++)
		 System.out.println(l1.get(i));
	}
}



