package com.kiran.www.homepage.userprofile.mappers;

import com.kiran.www.homepage.userprofile.dto.UpdateProfileRequest;
import com.kiran.www.homepage.userprofile.dto.ProfileResponse;
import com.kiran.www.homepage.userprofile.entity.Profile;
import com.kiran.www.homepage.userprofile.enums.AccountStatus;
import com.kiran.www.homepage.userprofile.enums.GenderStatus;
import com.kiran.www.homepage.userprofile.enums.ProfileStatus;
import lombok.Builder;
import org.springframework.stereotype.Component;

@Builder
@Component
public class ProfileMappers {

    public Profile request (UpdateProfileRequest request) {
        if (request == null) {
            return null;
        }
        return Profile.builder()
                .fullName(trim(request.getFullName()))
                .email(normalizeEmail(request.getEmail()))
                .mobileNumber(trim(request.getMobileNumber()))
                .genderStatus(GenderStatus.UNSPECIFIED)
                .profileStatus(ProfileStatus.INCOMPLETE)
                .accountStatus(AccountStatus.ACTIVE)
                .build();

    }

    public ProfileResponse response(Profile entity) {
        if (entity == null) {
            return null;
        }
        return ProfileResponse.builder()
                .userProfileId(entity.getUserProfileId())
                .fullName(entity.getFullName())
                .mobileNumber(entity.getMobileNumber())
                .email(entity.getEmail())
                .genderStatus(entity.getGenderStatus())
                .profilestatus(entity.getProfileStatus())
                .accountStatus(entity.getAccountStatus())
                .build();
    }
    public void updateRequest(Profile profile, UpdateProfileRequest request) {
        profile.setFullName(trim(request.getFullName()));
    }
    private String trim(String value) {
        return value == null ? null : value.trim();
    }
    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
