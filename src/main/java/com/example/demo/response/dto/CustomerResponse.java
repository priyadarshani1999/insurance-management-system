package com.example.demo.response.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse implements Serializable {
	private String id;
	private String customerName;
	private String email;
	private LocalDate dob;
	private String address;
	private String mobile;
	private List<String> policies;

}
