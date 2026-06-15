package com.abid.JobNest2.Repo;

import com.abid.JobNest2.Model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("""
        SELECT j FROM Job j
        WHERE
        (:keyword IS NULL OR :keyword = '' OR
         LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
         LOWER(j.jobProfile) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
         LOWER(j.jobDescription) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
         LOWER(j.techStack) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND
        (:location IS NULL OR :location = '' OR
         LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
    """)
    List<Job> searchJobs(@Param("keyword") String keyword,
                         @Param("location") String location);
}
