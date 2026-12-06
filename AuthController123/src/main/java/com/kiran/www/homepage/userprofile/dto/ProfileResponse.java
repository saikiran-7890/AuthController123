package com.kiran.www.homepage.userprofile.dto;

import com.kiran.www.homepage.userprofile.enums.AccountStatus;
import com.kiran.www.homepage.userprofile.enums.GenderStatus;
import com.kiran.www.homepage.userprofile.enums.ProfileStatus;
import com.kiran.www.homepage.userprofile.enums.ProfileType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileResponse {

    private Long userProfileId;
    private String fullName;
    private String email;
    private String mobileNumber;
    private GenderStatus genderStatus;      // declared here
    private ProfileStatus profilestatus;     // declared here
    private AccountStatus accountStatus;
}
