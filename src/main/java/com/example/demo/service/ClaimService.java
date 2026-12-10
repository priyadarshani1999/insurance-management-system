package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.query.NativeQuery.ReturnableResultNode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.example.demo.document.ClaimDocument;
import com.example.demo.document.CustomerDocument;
import com.example.demo.document.PolicyDocument;
import com.example.demo.enums.ClaimStatus;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.mapper.ClaimDataMapper;
import com.example.demo.repository.ClaimRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;
import com.example.demo.request.dto.ClaimRequest;
import com.example.demo.request.dto.ClaimResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClaimService {
	private final CustomerRepository customerRepository;
	private final ClaimRepository claimRepository;
	private final PolicyRepository policyRepository;

	public ClaimResponse createClaim(ClaimRequest request) {

		// Validate customer
		CustomerDocument customerDocument = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		// Validate policy
		PolicyDocument policyDocument = policyRepository.findById(request.getPolicyId())
				.orElseThrow(() -> new ResourceNotFoundException("Policy not found"));

		// validate customer policy relationship
		/*
		 * if (request.getCustomerId() == null ||
		 * policyDocument.getCustomerId().equals(request.getCustomerId())) { throw new
		 * BadRequestException("Policy does not belong to this customer."); }
		 */
		// Validate customer-policy relationship
		if (policyDocument.getCustomerId() == null) {
			throw new BadRequestException("Policy " + policyDocument.getId() + " has NULL customerId in DB");
		}
		if (!customerDocument.getId().equals(policyDocument.getCustomerId())) {
			throw new BadRequestException("Mismatch: Request customerId=" + customerDocument.getId()
					+ ", Policy customerId=" + policyDocument.getCustomerId());
		}

		// validate policy date
		if (request.getIncidentDate().isBefore(policyDocument.getStartDate())
				|| request.getIncidentDate().isAfter(policyDocument.getLastDate())) {
			throw new BadRequestException("Incident date must be in policy validity period");
		}

		if (request.getIncidentDate().isAfter(LocalDate.now())) {
			throw new BadRequestException("Incident date can not be in future.");
		}

		// Check null on policyDocument.getSumInsured()
		if (policyDocument.getSumInsured() == null) {
			throw new BadRequestException("Policy sum insured is not configured");
		}

		// Check claimAmount null and > 0
		if (request.getClaimAmount() == null || request.getClaimAmount().compareTo(BigDecimal.ZERO) <= 0) {
			throw new BadRequestException("Claim amount must be greater than zero");
		}

		// Now safe to compare BigDecimal values
		if (request.getClaimAmount().compareTo(policyDocument.getSumInsured()) > 0) {
			throw new BadRequestException("Claim amount cannot exceed the sum insured");
		}

		// Create claim
		ClaimDocument claim = ClaimDocument.builder().claimNumber("CLM-" + System.currentTimeMillis())
				.customerId(customerDocument.getId()).policyId(policyDocument.getId())
				.claimAmount(request.getClaimAmount()).incidentDate(request.getIncidentDate())
				.description(request.getDescription()).status(ClaimStatus.PENDING).createdAt(LocalDateTime.now())
				.build();
		ClaimDocument savedClaim = claimRepository.save(claim);
		return ClaimDataMapper.mapClaimDocumentToClaimResponse(savedClaim);
	}

	public ClaimResponse getClaimById(String id) {
		ClaimDocument response = claimRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Claim not found"));
		return ClaimDataMapper.mapClaimDocumentToClaimResponse(response);
	}

	public Page<ClaimResponse> getAllClaims(int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
		Page<ClaimDocument> document = claimRepository.findAll(pageable);
		return document.map(ClaimDataMapper::mapClaimDocumentToClaimResponse);
	}

	public List<ClaimDocument> findByCustomerId(String customerId) {
		if (claimRepository.findByCustomerId(customerId).isEmpty()) {
			throw new ResourceNotFoundException("Claim not found for this customer");
		}
		return claimRepository.findByCustomerId(customerId);
	}

	public List<ClaimDocument> findByClaimStatus(ClaimStatus status) {
		if (claimRepository.findByStatus(status).isEmpty()) {
			throw new ResourceNotFoundException("Claim not found for this status");
		}
		return claimRepository.findByStatus(status);
	}

	public ClaimDocument updateStatus(String claimId, ClaimStatus status) {
		ClaimDocument document = claimRepository.findById(claimId)
				.orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
		if (document.getStatus() != ClaimStatus.PENDING) {
			throw new BadRequestException("Only pending claims can be updated");
		}

		if (status != ClaimStatus.APPROVED && status != ClaimStatus.REJECTED) {
			throw new BadRequestException("Invalid claim status");
		}
		document.setStatus(status);
		return claimRepository.save(document);
	}

	public void deleteClaim(String id) {
		ClaimDocument document = claimRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
		claimRepository.deleteById(id);

	}

}
