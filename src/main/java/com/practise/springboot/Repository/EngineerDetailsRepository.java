package com.practise.springboot;

import com.practise.springboot.Model.EngineerDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineerDetailsRepository extends JpaRepository<EngineerDetails, String> {
}
