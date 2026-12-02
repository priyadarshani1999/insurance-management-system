package com.example.demo.document;
import java.time.LocalDate;

import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Document(collection = "customers")
public class CustomerDocument {
	@Id
	private String id;
	
	@NotBlank(message = "Name is required")
	private String customerName;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Please enter valid email.")
	private String email;
	
	@NotNull(message = "DOB is required")
	@Past(message = "DOB must be in past.")
	private LocalDate dob;
	
	@NotBlank(message = "Address is required")
	@Size(min = 15, max = 200)
	private String address;
	
	@NotNull(message = "Mobile number is required.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digits.")
	private String mobile;
	
	@NotNull(message = "Policy Number is required")
	private String policyNumber;
	
	@NotBlank(message = "PolicyType is required.")
	private String policyType;
	
	@NotNull(message = "Premium amount is required.")
	private String premiumAmount;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public String getPremiumAmount() {
		return premiumAmount;
	}

	public void setPremiumAmount(String premiumAmount) {
		this.premiumAmount = premiumAmount;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

}
