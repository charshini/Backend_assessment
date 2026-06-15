package com.chubb.assessment.api.dto.response;

import java.util.List;

/**
 * Paginated envelope for policies, matching Angular Material server-side
 * pagination (AC1, AC2). Exposes totalElements and totalPages.
 *
 * @param content          policies on the current page (at most {@code size})
 * @param page             zero-based page index
 * @param size             requested page size
 * @param totalElements    total policies across all pages (AC2)
 * @param totalPages       total pages available (AC2)
 * @param first            whether this is the first page
 * @param last             whether this is the last page
 * @param numberOfElements records actually returned on this page
 */
public record PagePolicyResponse(
        List<PolicyResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last,
        int numberOfElements) {
}
