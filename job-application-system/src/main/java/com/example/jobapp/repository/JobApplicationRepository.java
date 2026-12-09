package com.example.jobapp.repository;
import com.example.jobapp.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
  List<JobApplication> findByStatus(JobApplication.Status status);
  List<JobApplication> findByCandidateNameContainingIgnoreCaseOrPositionContainingIgnoreCase(String n, String p);
}
