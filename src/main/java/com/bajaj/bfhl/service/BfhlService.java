package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;

/**
 * Service interface for BFHL data processing logic.
 */
public interface BfhlService {

    /**
     * Processes the input data array and returns categorised results.
     *
     * @param request the incoming request containing the data array
     * @return populated BfhlResponse with all computed fields
     */
    BfhlResponse processData(BfhlRequest request);
}
