package com.fieldnote.jobtracker.web.profile;

import com.fieldnote.jobtracker.application.CareerProfileService;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/profile")
public class CareerProfileController {
    private final CareerProfileService service;

    public CareerProfileController(CareerProfileService service) {
        this.service = service;
    }

    @GetMapping
    public CareerProfileResponse get(@AuthenticationPrincipal Jwt jwt) {
        return CareerProfileResponse.from(service.get(ownerId(jwt)));
    }

    @PutMapping
    public CareerProfileResponse save(@AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CareerProfileRequest request) {
        return CareerProfileResponse.from(service.save(request.toDomain(ownerId(jwt))));
    }

    private static UUID ownerId(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }
}
