package com.kiran.www.user.repository;

import com.kiran.www.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByUserName(String UserName);

    Optional<User> findByUserName(String username);

    Optional<User> findByEmail(String email);


}
