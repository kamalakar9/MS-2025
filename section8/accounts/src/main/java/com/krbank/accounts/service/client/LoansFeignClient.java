package com.krbank.accounts.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.krbank.accounts.dto.LoansDto;

@FeignClient("loans")
public interface LoansFeignClient {

	@GetMapping("/api/fetch")
	public ResponseEntity<LoansDto> fetchLoanDetails(@RequestParam String mobileNumber);

}
