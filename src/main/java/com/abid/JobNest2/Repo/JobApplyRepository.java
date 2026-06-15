package com.abid.JobNest2.Repo;


import com.abid.JobNest2.Model.JobApply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobApplyRepository extends JpaRepository<JobApply, Long> {
}

