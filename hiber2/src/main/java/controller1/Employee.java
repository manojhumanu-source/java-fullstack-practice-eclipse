package controller1;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
String emp_name;
@Id
int emp_id;
long emp_sal;
public String getEmp_name() {
	return emp_name;
}
public void setEmp_name(String emp_name) {
	this.emp_name = emp_name;
}
public int getEmp_id() {
	return emp_id;
}
public void setEmp_id(int emp_id) {
	this.emp_id = emp_id;
}
public long getEmp_sal() {
	return emp_sal;
}
public void setEmp_sal(long emp_sal) {
	this.emp_sal = emp_sal;
}
}
