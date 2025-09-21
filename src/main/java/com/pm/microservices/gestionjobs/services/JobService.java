package com.pm.microservices.gestionjobs.services;

import com.pm.microservices.gestionjobs.entities.Job;
import com.pm.microservices.gestionjobs.repo.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Optional<Job> getJobById(int id) {
        return jobRepository.findById(id);
    }

    public List<Job> getJobsByService(String service) {
        return jobRepository.findByService(service);
    }

    public Job updateJobStatus(int id, boolean isAvailable) {
        Optional<Job> optionalJob = jobRepository.findById(id);
        if (optionalJob.isPresent()) {
            Job existingJob = optionalJob.get();
            existingJob.setEtat(isAvailable);
            return jobRepository.save(existingJob);
        } else {
            return null;
        }
    }
}