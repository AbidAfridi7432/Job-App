package com.abid.JobNest2.Controller;

import com.abid.JobNest2.Model.Job;
import com.abid.JobNest2.Service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    private final JobService jobService;
    public HomeController(JobService jobService) {
        this.jobService = jobService;
    }


    // HOME
    @GetMapping({"/", "/home"})
    public String home() {
        return "index";
    }

    // ADD JOB
    @GetMapping("/addJob")
    public String addJob(Model model) {
        model.addAttribute("job", new Job());
        return "addJob";
    }

    @PostMapping("/addJob/save")
    public String saveJob(@ModelAttribute Job job) {
        jobService.save(job);
        return "redirect:/viewAllJobs";
    }

    // VIEW ALL JOBS
    @GetMapping("/viewAllJobs")
    public String viewJobs(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
//        model.addAttribute("isAdmin", true);
        return "viewAllJobs";
    }

    // VIEW ALL USER JOBS
    @GetMapping("/viewAllUserJob")
    public String viewUserJobs(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
//        model.addAttribute("isAdmin", false);
        return "viewAllUserJob";
    }

    // SEARCH JOBS
    @GetMapping("/jobs/search")
    public String searchJobs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            Model model) {

        List<Job> jobs = jobService.searchJobs(keyword, location);
        model.addAttribute("jobs", jobs);
        return "viewAllJobs";
    }

    // EDIT JOB
    @PutMapping("/job/edit/{id}")
    public String editJob(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.getJobById(id));
        return "editJob";
    }

    @PostMapping("/job/edit/{id}")
    public String updateJob(@ModelAttribute Job job) {
        jobService.save(job);
        return "redirect:/viewAllJobs";
    }

    // DELETE JOB
    @DeleteMapping("/job/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJobById(id);
        return "redirect:/viewAllJobs";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }


    //Actual work
    @GetMapping("/job/apply/{id}")
    public String apply() {
        return "jobApply";
    }



    @GetMapping("/AdminPanel")
    public String adminDashboard() {
        return "Admin-Panel";
    }

    @GetMapping("/newpanel")
    public String newpanel(){
        return "newpanel";
    }

}

