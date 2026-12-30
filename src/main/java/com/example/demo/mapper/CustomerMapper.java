package com.example.demo.mapper;

import com.example.demo.document.CustomerDocument;
import com.example.demo.response.dto.CustomerResponse;

public class CustomerMapper {
	public static CustomerResponse mapCustDocToCustResponse(CustomerDocument document) {
		return CustomerResponse.builder().id(document.getId()).customerName(document.getCustomerName())
				.email(document.getEmail()).dob(document.getDob()).address(document.getAddress())
				.mobile(document.getMobile()).policies(document.getPolicyNumber()).build();
	}

}
