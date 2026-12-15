package controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class pan {
	@Id
private String pan_no;

public String getPan_no() {
	return pan_no;
}

public void setPan_no(String pan_no) {
	this.pan_no = pan_no;
}
@OneToOne
person p1;

public person getP1() {
	return p1;
}

public void setP1(person p1) {
	this.p1 = p1;
}
}
