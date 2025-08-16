package model;

import java.util.Date;

import jakarta.persistence.Column;

public class Agreements {
	
	private int agrNr;
	
	private String firstName;
	
	private String lastName;
	
	private Date dob;
	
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

	@Override
	public String toString() {
		return "Agreements [agrNr=" + agrNr + ", firstName=" + firstName + ", lastName=" + lastName + ", dob=" + dob
				+ ", phoneNumber=" + phoneNumber + "]";
	}
	
	

}
