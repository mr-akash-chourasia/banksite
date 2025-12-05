package com.medha.sdfcbankProject_withSpring.Repositry;

import com.medha.sdfcbankProject_withSpring.Model.AccountOpening;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepo extends JpaRepository<AccountOpening,Integer> {
    Optional<AccountOpening> findByAccnoAndPasswordAndName(Integer accno, String password, String name);

}
