package com.fieldnote.jobtracker.domain.model;

import java.util.List;

public record ApplicationPage(List<JobApplication> items, int page, int size, long totalItems, int totalPages) {
    public ApplicationPage {
        items = List.copyOf(items);
    }
}
