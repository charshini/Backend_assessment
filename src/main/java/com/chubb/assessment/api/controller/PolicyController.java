package com.chubb.assessment.api.controller;

import com.chubb.assessment.api.dto.response.PagePolicyResponse;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for the Policy Overview Dashboard (ticket APAC-2847).
 *
 * <p>Outline only — the controller stays thin and will delegate to the service
 * layer once it is wired. Business logic does not belong here.
 */
@RestController
@RequestMapping(PolicyController.BASE_PATH)
public class PolicyController {

    static final String BASE_PATH = "/api/policies";
    private static final String DEFAULT_PAGE = "0";
    private static final String DEFAULT_SIZE = "10";

    /**
     * Returns a paginated list of policies for the dashboard (AC1, AC2).
     *
     * @param page zero-based page index (default 0)
     * @param size maximum records per page (default 10)
     * @return a page of policies with totalElements/totalPages metadata
     */
    @GetMapping
    public ResponseEntity<PagePolicyResponse> getPolicies(
            @RequestParam(name = "page", defaultValue = DEFAULT_PAGE) @Min(0) int page,
            @RequestParam(name = "size", defaultValue = DEFAULT_SIZE) @Min(1) int size) {
        // TODO(APAC-2847): delegate to PolicyService once the service layer is wired.
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
