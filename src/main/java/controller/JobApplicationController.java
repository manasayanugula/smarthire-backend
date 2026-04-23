package com.manasa.smarthire.controller;

import com.manasa.smarthire.exception.JobNotFoundException;
import com.manasa.smarthire.dto.response.JobResponse;
import com.manasa.smarthire.entity.JobApplication;
import com.manasa.smarthire.repository.JobApplicationRepository;
import jakarta.validation.Valid;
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
    public JobResponse createJob(@Valid @RequestBody JobApplication job){
        JobApplication saved = repository.save(job);
        return mapToResponse(saved);
    }

    @GetMapping
    public List<JobResponse> getAllJobs() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @PutMapping("/{id}/status")
    public JobResponse updateJobStatus(@PathVariable Long id, @RequestParam String status) {
        JobApplication job = repository.findById(id)
                .orElseThrow(() -> new JobNotFoundException("Job not found with id: " + id));

        job.setStatus(com.manasa.smarthire.entity.ApplicationStatus.valueOf(status.toUpperCase()));
        return mapToResponse(repository.save(job));

    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        repository.deleteById(id);
        return "Job deleted successfully";
    }

    private JobResponse mapToResponse(JobApplication job) {
        return new JobResponse(
                job.getId(),
                job.getCompanyName(),
                job.getJobTitle(),
                job.getStatus(),
                job.getDateApplied(),
                job.getApplicationLink()
        );
    }
}