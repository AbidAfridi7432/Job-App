package com.abid.JobNest2.Service;

import com.abid.JobNest2.Model.JobApply;
import com.abid.JobNest2.Repo.JobApplyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplyService {

    private final JobApplyRepository repository;

    public JobApplyService(JobApplyRepository repository) {
        this.repository = repository;
    }

    public void save(JobApply jobApply) {
        repository.save(jobApply);
    }

    public List<JobApply> getAllApplications() {
        return repository.findAll();
    }
}

