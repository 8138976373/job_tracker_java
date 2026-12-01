package com.fieldnote.jobtracker.infrastructure.persistence;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "career_profile")
public class CareerProfileEntity {
    @Id
    @Column(name = "owner_id")
    private UUID ownerId;

    @Column(nullable = false, length = 160) private String position;
    @Column(nullable = false, length = 160) private String company;
    @Column(name = "company_details", nullable = false, length = 2000) private String companyDetails;
    @Column(name = "current_ctc", nullable = false, length = 100) private String currentCtc;
    @Column(name = "expected_ctc", nullable = false, length = 100) private String expectedCtc;
    @Column(name = "experience_years", nullable = false, length = 80) private String experienceYears;
    @Column(name = "experience_start_date") private LocalDate experienceStartDate;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "experience_details", nullable = false, columnDefinition = "jsonb")
    private List<String> experienceDetails;
    @Column(name = "current_location", nullable = false, length = 160) private String currentLocation;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "expected_locations", nullable = false, columnDefinition = "jsonb")
    private List<String> expectedLocations;

    protected CareerProfileEntity() { }

    static CareerProfileEntity from(CareerProfile profile) {
        var entity = new CareerProfileEntity();
        entity.ownerId = profile.ownerId();
        entity.position = profile.position();
        entity.company = profile.company();
        entity.companyDetails = profile.companyDetails();
        entity.currentCtc = profile.currentCtc();
        entity.expectedCtc = profile.expectedCtc();
        entity.experienceYears = profile.experienceYears();
        entity.experienceStartDate = profile.experienceStartDate();
        entity.experienceDetails = profile.experienceDetails();
        entity.currentLocation = profile.currentLocation();
        entity.expectedLocations = profile.expectedLocations();
        return entity;
    }

    CareerProfile toDomain() {
        return new CareerProfile(ownerId, position, company, companyDetails, currentCtc,
                expectedCtc, experienceYears, experienceStartDate, experienceDetails,
                currentLocation, expectedLocations);
    }
}
