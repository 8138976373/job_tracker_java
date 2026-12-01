package com.bala.jobtracker.controller.jobapplication;

import com.bala.jobtracker.model.jobapplication.ApplicationSummary;

public record ApplicationSummaryResponse(long total, long active, long interviews, long offers, long rejected) {
    static ApplicationSummaryResponse from(ApplicationSummary summary) {
        return new ApplicationSummaryResponse(summary.total(), summary.active(), summary.interviews(), summary.offers(), summary.rejected());
    }
}
