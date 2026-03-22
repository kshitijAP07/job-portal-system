package com.jobportal.jobportal.application;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findBySeekerId(int seekerId);

    boolean existsByJobIdAndSeekerId(int jobId, int seekerId);
}