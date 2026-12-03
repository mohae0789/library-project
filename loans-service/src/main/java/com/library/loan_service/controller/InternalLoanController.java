package com.library.loan_service.controller;

import com.library.loan_service.dto.LoanResponse;
import com.library.loan_service.service.LoanService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Service-to-service endpoints for Fine Service. NOT routed by the API Gateway
 * (no route matches /internal/**, and the discovery locator must stay disabled).
 */
@RestController
@RequestMapping("/internal/loans")
public class InternalLoanController {

    private final LoanService service;

    public InternalLoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping("/overdue")
    public List<LoanResponse> overdue() {
        return service.overdue();
    }

    @GetMapping("/{loanId}")
    public LoanResponse get(@PathVariable("loanId") Long loanId) {
        return service.get(loanId);
    }
}
