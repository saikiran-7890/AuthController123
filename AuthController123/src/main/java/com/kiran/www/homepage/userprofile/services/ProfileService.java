package com.kiran.www.homepage.userprofile.services;

import com.kiran.www.homepage.userprofile.dto.ChangeContactRequest;
import com.kiran.www.homepage.userprofile.dto.ChangeMobileRequest;
import com.kiran.www.homepage.userprofile.dto.UpdateProfileRequest;
import com.kiran.www.homepage.userprofile.dto.ProfileResponse;
import com.kiran.www.homepage.userprofile.dto.VerifyContactRequest;
import com.kiran.www.homepage.userprofile.entity.Profile;

import java.util.List;

public interface ProfileService {


    ProfileResponse create(UpdateProfileRequest request);
    List<ProfileResponse> getAll();
    ProfileResponse getById(Long profileId);
    ProfileResponse update(Long profileId, UpdateProfileRequest request);
    ProfileResponse requestEmailChange(Long profileId, ChangeContactRequest request);
    void sendLoginOtp(String identifier);
    void requestMobileChange(Long profileId, ChangeMobileRequest request);
    void verifyOtp(Long profileId, VerifyContactRequest request);
    ProfileResponse deactivate(Long profileId);
    void delete(Long profileId);


}
