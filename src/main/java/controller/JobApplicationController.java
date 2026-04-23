package com.manasa.smarthire.controller;

import com.manasa.smarthire.entity.JobApplication;
import com.manasa.smarthire.repository.JobApplicationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobApplicationController {

    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public JobApplication createJob(@RequestBody JobApplication job) {
        return repository.save(job);
    }

    @GetMapping
    public List<JobApplication> getAllJobs() {
        return repository.findAll();
    }

    @PutMapping("/{id}/status")
    public JobApplication updateJobStatus(@PathVariable Long id, @RequestParam String status) {
        JobApplication job = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setStatus(com.manasa.smarthire.entity.ApplicationStatus.valueOf(status.toUpperCase()));
        return repository.save(job);
    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        repository.deleteById(id);
        return "Job deleted successfully";
    }
}