package com.practise.springboot;

import com.practise.springboot.Model.DetailWrapper;
import com.practise.springboot.Model.EngineerDetails;
import com.practise.springboot.Model.EngineerDetailsDto;
import com.practise.springboot.Model.SoftwareEngineer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    private final EngineerDetailsRepository engineerDetailsRepository;

    @Autowired private ServiceMapper mapper;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository, EngineerDetailsRepository engineerDetailsRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.engineerDetailsRepository = engineerDetailsRepository;
    }
    // Create New Engineer
    public void newSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }
    // Add EngineerDetails
    public void newEngineerDetails(EngineerDetails details) {
        engineerDetailsRepository.save(details);
    }
    // Read single
    public Optional<SoftwareEngineer> getEngineerById(int id) {
        return softwareEngineerRepository.findById(id);
    }
    // Read all
    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }
    // Read all Details
    public List<EngineerDetails> getAllDetails() {
        return engineerDetailsRepository.findAll();
    }
    // Update Engineer
    public void updateSoftwareEngineer(int id, SoftwareEngineer engineer) {
//        if (engineer.getId() != id){
//            throw new IllegalArgumentException("ID in the path does not match ID in the request body");
//        }
        SoftwareEngineer existingEngineer = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new ExceptionHandlers.ResourceNotFoundException("Software Engineer not found with ID: " + id));

        // Update the *existing* entity fields with data from the *incoming* object
        existingEngineer.setName(engineer.getName());
        existingEngineer.setTechstack(engineer.getTechstack());

        // Save the modified *existing* entity back to the database
        softwareEngineerRepository.save(existingEngineer);
    }
    // Delete Engineer
    public void deleteSoftwareEngineer(int id) {
        softwareEngineerRepository.deleteById(id);
    }

    public List<EngineerDetailsDto> getDetails(String Name/*, String Address, int Age, String Gender, String Phone*/) {
        List<EngineerDetails> record = mapper.fetchDetails(Name);
//        DetailWrapper wrapper = new DetailWrapper();
//        wrapper.setResponseDetails(record);
        return record;
    }
}


//    public Map<String,Object> newSoftwareEngineer(@RequestParam String name, @RequestParam String techstack) {
//        Map<String,Object> newS = new SoftwareEngineer(name, techstack);
//        return
//    }