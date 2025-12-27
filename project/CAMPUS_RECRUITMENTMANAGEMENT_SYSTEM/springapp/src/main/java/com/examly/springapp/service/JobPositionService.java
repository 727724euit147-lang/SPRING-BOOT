package com.examly.springapp.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionService {

    @Autowired
    JobPositionRepository repo;

    public JobPosition addJobPosition(JobPosition jobPosition) {
      return repo.save(jobPosition);
    }


    public List<JobPosition> getAllJobPositions() {
      return repo.findAll();
    }

    public Optional<JobPosition> getJobPositionById(int id) {
      return repo.findById(id);
    }

   public JobPosition updateJobPosition(int id,JobPosition jobPosition){
    jobPosition.setPositionId(id);
    return repo.save(jobPosition);
   } 
    public List<JobPosition> searchJobPosition(String keyword){
       return repo.findByPositionTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }
}




  