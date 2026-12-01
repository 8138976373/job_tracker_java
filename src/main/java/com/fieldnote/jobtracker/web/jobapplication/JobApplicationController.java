package com.fieldnote.jobtracker.web.jobapplication;

import com.fieldnote.jobtracker.application.JobApplicationService;
import com.fieldnote.jobtracker.domain.model.ApplicationStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequestMapping("/api/v1/job-applications")
public class JobApplicationController {
    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public ApplicationSummaryResponse summary(@AuthenticationPrincipal Jwt jwt) {
        return ApplicationSummaryResponse.from(service.summary(ownerId(jwt)));
    }

    @GetMapping
    public PageResponse<JobApplicationResponse> list(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) ApplicationStatus status,
            @RequestParam(required = false) @Size(max = 100) String search,
            @RequestParam(defaultValue = "0") @Min(0) @Max(100000) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
        return PageResponse.from(service.list(ownerId(jwt), status, search, page, size));
    }

    @GetMapping("/{id}")
    public JobApplicationResponse get(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        return JobApplicationResponse.from(service.get(ownerId(jwt), id));
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponse> create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody JobApplicationRequest request) {
        var created = service.create(ownerId(jwt), request.toDraft());
        return ResponseEntity.created(URI.create("/api/v1/job-applications/" + created.id())).body(JobApplicationResponse.from(created));
    }

    @PutMapping("/{id}")
    public JobApplicationResponse update(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id,
            @Valid @RequestBody UpdateJobApplicationRequest request) {
        var updated = service.update(ownerId(jwt), id, request.version(), request.application().toDraft());
        return JobApplicationResponse.from(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        service.delete(ownerId(jwt), id);
    }

    private static UUID ownerId(Jwt jwt) { return UUID.fromString(jwt.getSubject()); }
}
