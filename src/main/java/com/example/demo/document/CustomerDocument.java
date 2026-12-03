package com.example.demo.document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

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
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate dob;

	@NotBlank(message = "Address is required")
	@Size(min = 15, max = 200)
	private String address;

	@NotNull(message = "Mobile number is required.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digits.")
	private String mobile;

	private List<String> policyNumber = new ArrayList<>();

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

	public List<String> getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(List<String> policyNumber) {
		this.policyNumber = policyNumber;
	}

}
