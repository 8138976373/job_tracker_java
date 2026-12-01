package com.bala.jobtracker.repository.profile;

import com.bala.jobtracker.entities.CareerProfileEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringCareerProfileRepository extends JpaRepository<CareerProfileEntity, UUID> { }
