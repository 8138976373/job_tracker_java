package com.bala.jobtracker.repository.jobapplication;

import com.bala.jobtracker.entities.JobApplicationEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface SpringJobApplicationRepository extends JpaRepository<JobApplicationEntity, UUID>, JpaSpecificationExecutor<JobApplicationEntity> {
    long countByOwnerId(UUID ownerId);

    @Query("select new com.bala.jobtracker.repository.jobapplication.ApplicationStatusCount(application.status, count(application)) from JobApplicationEntity application where application.ownerId = :ownerId group by application.status")
    List<ApplicationStatusCount> countsByStatus(@Param("ownerId") UUID ownerId);
}
