package com.moumita.jobengine.repository;

import com.moumita.jobengine.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface JobRepository extends JpaRepository<Job, UUID>{
    @NativeQuery("""
                SELECT *
                FROM jobs
                WHERE status = 'SCHEDULED'
                 AND next_run_at <= :now
                ORDER BY next_run_at
                LIMIT :batchSize
                FOR UPDATE SKIP LOCKED
            """)
    List<Job> findDueJobsForUpdate(
            @Param("now") Instant now,
            @Param("batchSize") int batchSize
    );
}
