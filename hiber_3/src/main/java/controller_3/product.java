package controller_3;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class product {
	@Id
	private int pr_id;
	private String pr_name;
	private String color;
	public int getPr_id() {
		return pr_id;
	}
	public void setPr_id(int pr_id) {
		this.pr_id = pr_id;
	}
	public String getPr_name() {
		return pr_name;
	}
	public void setPr_name(String pr_name) {
		this.pr_name = pr_name;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}

}
