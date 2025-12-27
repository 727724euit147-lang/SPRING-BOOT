
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.repository.JobPositionRepository;
import com.examly.springapp.service.JobPositionService;
import com.examly.springapp.model.JobPosition;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {

 

 @Autowired
 JobPositionService service;

 @Autowired
 JobPositionRepository repo;


    @PostMapping
   public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition j){
        return new ResponseEntity<>(service.addJobPosition(j),HttpStatus.CREATED);
    }
   @GetMapping
   public ResponseEntity<List<JobPosition>> getAllJobPositions(){
    return ResponseEntity.ok(service.getAllJobPositions());
    }

     @GetMapping("/{id}")
    public JobPosition get(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }
  
    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> set4(@PathVariable int id,@RequestBody JobPosition position){
        return ResponseEntity.ok(service.updateJobPosition(id, position));
    }

   @GetMapping("/search/{keyword}")
   public ResponseEntity<List<JobPosition>> searchByKeyword(@PathVariable String keyword) {
       return ResponseEntity.ok(service.searchJobPosition(keyword));
   }


}


  


