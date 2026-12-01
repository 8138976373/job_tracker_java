package com.fieldnote.jobtracker.web.jobapplication;

import com.fieldnote.jobtracker.domain.model.ApplicationPage;
import java.util.List;

public record PageResponse<T>(List<T> items, int page, int size, long totalItems, int totalPages) {
    public PageResponse { items = List.copyOf(items); }

    static PageResponse<JobApplicationResponse> from(ApplicationPage page) {
        return new PageResponse<>(page.items().stream().map(JobApplicationResponse::from).toList(), page.page(), page.size(), page.totalItems(), page.totalPages());
    }
}
