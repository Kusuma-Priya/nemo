package entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "AGREEMENTS")
public class AgreementsEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int agrNr;
	
	@Column
	private String firstName;
	
	@Column
	private String lastName;
	
	@Column
	private Date dob;
	
	@Column
	private int phoneNumber;

	public int getAgrNr() {
		return agrNr;
	}

	public void setAgrNr(int agrNr) {
		this.agrNr = agrNr;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public int getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	
	

}
