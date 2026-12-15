package wrapperclass;

import java.util.ArrayList;

public class employeee {
	
	String emp_name;
	int emp_id;
	double emp_sal;
	
	public employeee(String emp_name, int emp_id, double emp_sal) {
		super();
		this.emp_name = emp_name;
		this.emp_id = emp_id;
		this.emp_sal = emp_sal;
	}

	
	public String toString() {
		return "employeee [emp_name=" + emp_name + ", emp_id=" + emp_id + ", emp_sal=" + emp_sal + "]";
	}
	public static void main(String[] args) {
	 ArrayList<employeee>l1=new ArrayList<employeee>();
	 
	 l1.add(new employeee("raja",101,59950.5));
	 l1.add(new employeee("rani",102,59950.5));
	 l1.add(new employeee("jaggu",103,59950.5));
	 l1.add(new employeee("abc",104,59950.5));
	 for(int i=0;i<l1.size();i++)
		 System.out.println(l1.get(i));
	}
}
