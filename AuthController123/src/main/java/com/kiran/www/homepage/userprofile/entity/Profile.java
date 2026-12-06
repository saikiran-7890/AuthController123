package com.kiran.www.homepage.userprofile.entity;

import com.kiran.www.homepage.userprofile.enums.AccountStatus;
import com.kiran.www.homepage.userprofile.enums.ContactType;
import com.kiran.www.homepage.userprofile.enums.GenderStatus;
import com.kiran.www.homepage.userprofile.enums.ProfileStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "user_profile")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userProfileId;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String mobileNumber;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "contact_type")                 // was nullable = false
    private ContactType contactType;

    @Builder.Default                               // so the builder keeps ACTIVE
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus accountStatus = AccountStatus.ACTIVE;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender_status")
    private GenderStatus genderStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "profile_status")
    private ProfileStatus profileStatus;

    private LocalDateTime deletionRequestedAt;

    @Column(name = "new_value")                    // was nullable = false
    private String newValue;

    @Column(name = "otp", length = 6)
    private String otp;

    @Column(name = "expires_at")                   // was nullable = false
    private LocalDateTime expiresAt;

    //private boolean used;
}