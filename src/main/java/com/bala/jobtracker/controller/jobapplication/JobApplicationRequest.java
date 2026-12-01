package com.bala.jobtracker.controller.jobapplication;

import com.bala.jobtracker.model.jobapplication.ApplicationStatus;
import com.bala.jobtracker.model.jobapplication.JobApplicationDraft;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record JobApplicationRequest(
        @PastOrPresent LocalDate dateApplied,
        @NotBlank @Size(max = 160) String position,
        @NotBlank @Size(max = 160) String company,
        @NotBlank @Size(max = 160) String location,
        @NotBlank @Size(max = 80) String experience,
        @NotBlank @Size(max = 80) String portal,
        @Size(max = 2048) @Pattern(regexp = "^$|https?://\\S+$", message = "Use an http or https job link.") String jobLink,
        @NotNull ApplicationStatus status,
        @Size(max = 2000) String notes) {

    public JobApplicationDraft toDraft() {
        return new JobApplicationDraft(dateApplied, position, company, location, experience, portal, jobLink, status, notes);
    }
}
