package com.abid.JobNest2.Controller;

import com.abid.JobNest2.Model.JobApply;
import com.abid.JobNest2.Service.JobApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Controller
public class JobApplyController {

    @Autowired
    private final JobApplyService service;

    public JobApplyController(JobApplyService service) {
        this.service = service;
    }

    // SHOW APPLY FORM
    @GetMapping("/job-apply")
    public String showForm() {
        return "jobApply";
    }

    // SUBMIT APPLICATION
    @PostMapping("/job-apply")
    public String submit(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String education,
            @RequestParam String position,
            @RequestParam String experience,
            @RequestParam("resume") MultipartFile resume
    ) throws Exception {

        String uploadDir = "src/main/resources/static/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String fileName = resume.getOriginalFilename();
        resume.transferTo(new File(uploadDir + fileName));

        JobApply app = new JobApply();
        app.setFirstName(firstName);
        app.setLastName(lastName);
        app.setEmail(email);
        app.setPhone(phone);
        app.setEducation(education);
        app.setPosition(position);
        app.setExperience(experience);
        app.setResume(fileName);

        service.save(app);

        return "redirect:/Application";
    }

    // ADMIN VIEW
    @GetMapping("/viewApplication")
    public String view(Model model) {
        model.addAttribute("applications", service.getAllApplications());
        return "Application";
    }
}
