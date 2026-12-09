package com.example.jobapp.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity @Table(name="job_applications")
public class JobApplication {
  public enum Status { APPLIED, SHORTLISTED, INTERVIEW, OFFERED, HIRED, REJECTED }
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank @Size(max=100) private String candidateName;
  @NotBlank @Email @Size(max=150) private String email;
  @Size(max=20) private String phone;
  @NotBlank @Size(max=100) private String position;
  @Min(0) @Max(50) private Integer experienceYears;
  @Size(max=300) private String resumeLink;
  @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status = Status.APPLIED;
  @Size(max=1000) private String notes;
  private LocalDate appliedDate = LocalDate.now();
  public Long getId(){return id;} public void setId(Long v){id=v;}
  public String getCandidateName(){return candidateName;} public void setCandidateName(String v){candidateName=v;}
  public String getEmail(){return email;} public void setEmail(String v){email=v;}
  public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
  public String getPosition(){return position;} public void setPosition(String v){position=v;}
  public Integer getExperienceYears(){return experienceYears;} public void setExperienceYears(Integer v){experienceYears=v;}
  public String getResumeLink(){return resumeLink;} public void setResumeLink(String v){resumeLink=v;}
  public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
  public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
  public LocalDate getAppliedDate(){return appliedDate;} public void setAppliedDate(LocalDate v){appliedDate=v;}
}
