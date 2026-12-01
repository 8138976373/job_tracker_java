package com.fieldnote.jobtracker.infrastructure.persistence;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringCareerProfileRepository extends JpaRepository<CareerProfileEntity, UUID> { }
