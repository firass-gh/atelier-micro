package com.pm.microservices.gestionjobs.controllers;

import com.pm.microservices.gestionjobs.entities.Job;
import com.pm.microservices.gestionjobs.services.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable int id) {
        Optional<Job> job = jobService.getJobById(id);
        return job.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/service/{serviceName}")
    public List<Job> getJobsByService(@PathVariable String serviceName) {
        return jobService.getJobsByService(serviceName);
    }

    @PatchMapping("/{id}/etat")
    public ResponseEntity<Job> updateJobStatus(@PathVariable int id, @RequestParam("disponible") boolean isAvailable) {
        Job updatedJob = jobService.updateJobStatus(id, isAvailable);
        if (updatedJob != null) {
            return ResponseEntity.ok(updatedJob);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}