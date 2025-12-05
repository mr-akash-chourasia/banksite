package com.medha.sdfcbankProject_withSpring.Repositry;

import com.medha.sdfcbankProject_withSpring.Model.Ragiser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ragisterrepositry extends JpaRepository<Ragiser,Integer> {
 //   Optional<ragisterrepositry> findByEmailAndPassword(String userEmail, String password);
}


