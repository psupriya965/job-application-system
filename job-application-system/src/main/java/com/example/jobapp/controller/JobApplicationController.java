package com.example.jobapp.controller;
import com.example.jobapp.model.JobApplication;
import com.example.jobapp.repository.JobApplicationRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/applications")
public class JobApplicationController {
  private final JobApplicationRepository repo;
  public JobApplicationController(JobApplicationRepository r){repo=r;}
  @GetMapping public List<JobApplication> list(@RequestParam(required=false) String q, @RequestParam(required=false) JobApplication.Status status){
    if(status!=null) return repo.findByStatus(status);
    if(q!=null && !q.isBlank()) return repo.findByCandidateNameContainingIgnoreCaseOrPositionContainingIgnoreCase(q,q);
    return repo.findAll();
  }
  @GetMapping("/{id}") public ResponseEntity<JobApplication> get(@PathVariable Long id){ return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
  @PostMapping public JobApplication create(@Valid @RequestBody JobApplication a){ a.setId(null); return repo.save(a); }
  @PutMapping("/{id}") public ResponseEntity<JobApplication> update(@PathVariable Long id, @Valid @RequestBody JobApplication a){
    if(!repo.existsById(id)) return ResponseEntity.notFound().build(); a.setId(id); return ResponseEntity.ok(repo.save(a)); }
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ repo.deleteById(id); return ResponseEntity.noContent().build(); }
  @GetMapping("/stats") public Map<String,Long> stats(){
    Map<String,Long> m=new LinkedHashMap<>(); m.put("TOTAL",repo.count());
    for(var s: JobApplication.Status.values()) m.put(s.name(),(long)repo.findByStatus(s).size()); return m; }
}
