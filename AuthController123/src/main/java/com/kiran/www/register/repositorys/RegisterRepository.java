package com.kiran.www.register.repositorys;

import com.kiran.www.register.entity.Register;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegisterRepository extends JpaRepository<Register,Long> {

    boolean existsByEmail(String Email);
    Optional<Register> findByEmailIgnoreCase(String email);
}
