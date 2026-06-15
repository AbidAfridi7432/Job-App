package com.abid.JobNest2.Service;

//import com.abid.JobNest2.Controller.Job;
import com.abid.JobNest2.Model.Job;
import com.abid.JobNest2.Repo.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    public static Object getTotalUsers;
    private final JobRepository jobRepository;


    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public void save(Job job) {
        jobRepository.save(job);
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Job ID: " + id));
    }

    public void deleteJobById(Long id) {
        jobRepository.deleteById(id);
    }

    public List<Job> searchJobs(String keyword, String location) {
        return jobRepository.searchJobs(keyword, location);
    }
}
