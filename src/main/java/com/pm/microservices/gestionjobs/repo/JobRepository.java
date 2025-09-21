package com.pm.microservices.gestionjobs.repo;

import com.pm.microservices.gestionjobs.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Integer> {

    List<Job> findByService(String service);
}