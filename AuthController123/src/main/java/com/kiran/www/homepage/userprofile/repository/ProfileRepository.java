package com.kiran.www.homepage.userprofile.repository;

import com.kiran.www.homepage.userprofile.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProfileRepository extends JpaRepository<Profile,Long> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndUserProfileIdNot(String email, Long userProfileId);

    boolean existsByMobileNumberAndUserProfileIdNot(String mobileNumber, Long userProfileId);
    boolean existsByMobileNumberAndUserProfileId(String mobileNumber, Long userProfileId);

    boolean existsByEmailAndUserProfileId(String email, Long userProfileId);


    boolean existsByMobileNumber(String mobileNumber);

    Optional<Profile> findByEmailOrMobileNumber(String email, String mobileNumber);
}
