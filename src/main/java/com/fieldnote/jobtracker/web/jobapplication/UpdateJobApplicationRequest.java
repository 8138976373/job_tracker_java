package com.fieldnote.jobtracker.web.jobapplication;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public record UpdateJobApplicationRequest(@NotNull @Min(0) Long version, @Valid @NotNull JobApplicationRequest application) {
}
