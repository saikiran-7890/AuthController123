package com.kiran.www.login.repository;

import com.kiran.www.login.entity.Login;
import com.kiran.www.login.enums.LoginStatus;
import com.kiran.www.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Login,Long> {

    Optional<Login> findByUserEmail(String userEmail);
    boolean existsByUserAndLoginStatus(User user, LoginStatus loginStatus);
}
