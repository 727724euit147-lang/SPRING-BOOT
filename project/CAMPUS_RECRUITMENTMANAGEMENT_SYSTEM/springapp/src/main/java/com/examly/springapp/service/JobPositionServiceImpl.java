// package com.examly.springapp.service;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.JobPosition;
// import com.examly.springapp.repository.JobPositionRepository;

// @Service
// public class JobPositionServiceImpl implements JobPositionService {

//     private final JobPositionRepository jobPositionRepository;

//     @Autowired
//     public JobPositionServiceImpl(JobPositionRepository jobPositionRepository) {
//         this.jobPositionRepository = jobPositionRepository;
//     }

//     @Override
//     public JobPosition createJobPosition(JobPosition jobPosition) {
//         return jobPositionRepository.save(jobPosition);
//     }

//     @Override
//     public List<JobPosition> findAllJobPositions() {
//         return jobPositionRepository.findAll();
//     }

//     @Override
//     public JobPosition findJobPositionById(Long id) {
//         return jobPositionRepository.findById(id).orElse(null);
//     }

//     @Override
//     public JobPosition updateJobPosition(Long id, JobPosition jobPositionDetails) {
//         Optional<JobPosition> optionalPosition = jobPositionRepository.findById(id);
//         if (optionalPosition.isPresent()) {
//             JobPosition existingPosition = optionalPosition.get();
//             // Update fields based on test requirements
//             existingPosition.setPositionTitle(jobPositionDetails.getPositionTitle());
//             existingPosition.setDescription(jobPositionDetails.getDescription());
//             existingPosition.setLocation(jobPositionDetails.getLocation());
//             existingPosition.setOpenings(jobPositionDetails.getOpenings());
            
//             // Note: Department linkage isn't updated in Test 70's request body, 
//             // so we assume it remains the same or is handled elsewhere.

//             return jobPositionRepository.save(existingPosition);
//         } else {
//             return null; // Handle not found scenario
//         }
//     }

 

//     @Override
//     public List<JobPosition> searchJobPositionsByKeyword(String keyword) {
//         // This uses a custom method defined in the repository
//         return jobPositionRepository.findByPositionTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
//     }
// }
