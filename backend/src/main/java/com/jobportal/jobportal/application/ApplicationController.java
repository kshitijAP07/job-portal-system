package com.jobportal.jobportal.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository repository;

    // ✅ APPLY JOB
    @PostMapping
    public ResponseEntity<?> apply(@RequestBody Application application) {
        try {
            Application saved = repository.save(application);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    // ✅ GET BY SEEKER
    @GetMapping("/seeker/{id}")
    public List<Application> getBySeeker(@PathVariable int id) {
        return repository.findBySeekerId(id);
    }

    // ✅ CHECK
    @GetMapping("/check")
    public boolean check(
            @RequestParam int jobId,
            @RequestParam int seekerId) {

        return repository.existsByJobIdAndSeekerId(jobId, seekerId);
    }
}