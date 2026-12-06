package com.kiran.www.homepage.userprofile.services;



import com.kiran.www.homepage.userprofile.dto.ChangeContactRequest;
import com.kiran.www.homepage.userprofile.dto.ChangeMobileRequest;
import com.kiran.www.homepage.userprofile.dto.ProfileResponse;
import com.kiran.www.homepage.userprofile.dto.UpdateProfileRequest;
import com.kiran.www.homepage.userprofile.dto.VerifyContactRequest;
import com.kiran.www.homepage.userprofile.entity.Profile;
import com.kiran.www.homepage.userprofile.enums.AccountStatus;
import com.kiran.www.homepage.userprofile.enums.ContactType;
import com.kiran.www.homepage.userprofile.enums.ProfileStatus;
import com.kiran.www.homepage.userprofile.exceptions.DuplicateRecordException;
import com.kiran.www.homepage.userprofile.exceptions.InvalidEmailException;
import com.kiran.www.homepage.userprofile.exceptions.InvalidMobileException;
import com.kiran.www.homepage.userprofile.exceptions.ProfileNotFoundException;
import com.kiran.www.homepage.userprofile.mappers.ProfileMappers;
import com.kiran.www.homepage.userprofile.repository.ProfileRepository;
import com.kiran.www.user.exceptions.UserNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private static final int OTP_VALID_MINUTES = 5;

    private final SecureRandom random = new SecureRandom();

    private final ProfileRepository profileRepository;
    private final ProfileMappers profileMappers;
    private final EmailService emailService;

    private String generateOtp() {
        return String.format("%06d", random.nextInt(1_000_000));
    }

    private void generateOtp(Profile profile) {
        String otp = generateOtp();
        profile.setOtp(otp);
        profile.setExpiresAt(LocalDateTime.now().plusMinutes(OTP_VALID_MINUTES));
        profileRepository.save(profile);
    }
    @Override
    @Transactional
    public void sendLoginOtp(String identifier) {
        Profile profile = profileRepository.findByEmailOrMobileNumber(identifier, identifier)
                .orElseThrow(() -> new InvalidEmailException(" User not found"));
        generateOtp(profile);
        // emailService.sendOtp(profile.getEmail(), profile.getOtp());
        System.out.println("OTP for testing: " + profile.getOtp());
    }

    @Override
    @Transactional
    public ProfileResponse create(UpdateProfileRequest request){

        if (profileRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateRecordException("Email already registered");
        }
        if (!request.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new InvalidEmailException("Invalid email. '@' and valid domain are mandatory");
        }

        if (profileRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new InvalidMobileException(" Mobile number already registered");
        }

        if (request.getMobileNumber() == null || !request.getMobileNumber().matches("^[6-9]\\d{9}$")) {
            throw new InvalidMobileException("Invalid mobile number. Mobile number must be 10 digits and start with 6-9");
        }

        log.info("request genderStatus = {}", request.getGenderStatus());
        Profile profile = Profile.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .genderStatus(request.getGenderStatus())
                .profileStatus(ProfileStatus.ACTIVE)
                .accountStatus(AccountStatus.ACTIVE)
                .build();
        return profileMappers.response(profileRepository.save(profile));

    }

    @Override
    @Transactional
    public ProfileResponse getById(Long profileId){
        Profile profile = profileRepository.findById(profileId).orElseThrow(()->
                   new ProfileNotFoundException(" Profile not there please update "+profileId));
        return profileMappers.response(profile);

    }

    @Override
    @Transactional
    public List<ProfileResponse> getAll() {
        return profileRepository.findAll().stream().map(profileMappers::response).toList();
    }

    @Override
    @Transactional
    public ProfileResponse update(Long profileId, UpdateProfileRequest request) {
        Profile profile = profileRepository.findById(profileId).orElseThrow(()->
                        new ProfileNotFoundException(" Profile not Found with "+ profileId));
        profile.setFullName(request.getFullName());
        return profileMappers.response(profileRepository.save(profile));
    }


    @Override
    @Transactional
    public ProfileResponse requestEmailChange(Long profileId, ChangeContactRequest request) {

        Profile profile = profileRepository.findById(profileId).orElseThrow(() ->
                        new ProfileNotFoundException("Profile not found"));

        String newEmail = request.getNewEmail() == null ? "" : request.getNewEmail().trim().toLowerCase();

        if (newEmail.isBlank()) {
            throw new InvalidEmailException("Email is required");
        }

        if (!newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new InvalidEmailException(" Please provide a valid email address");
        }

        // Check email already registered with another profile
        if (profileRepository.existsByEmailAndUserProfileIdNot(newEmail, profileId)) {
            throw new DuplicateRecordException("Email already registered");
        }

        // Check email already registered with the current profile
        if (profileRepository.existsByEmailAndUserProfileId(newEmail, profileId)) {
            throw new DuplicateRecordException("Email already registered");
        }

        profile.setEmail(newEmail);

        Profile updatedProfile = profileRepository.save(profile);

        return profileMappers.response(updatedProfile);
    }


    @Override
    @Transactional
    public void requestMobileChange(Long profileId, ChangeMobileRequest request){
        startContactChange(profileId, ContactType.MOBILE, request.getNewMobileNumber());

    }

    private void startContactChange(Long profileId, ContactType type, String newValue){

        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException(" Profile not found"));

        if (type == ContactType.EMAIL && profileRepository.existsByEmail(newValue)){
            throw new DuplicateRecordException(" Email already in use try other");

        }

        String otp = String.valueOf(new java.util.Random().nextInt(900000) + 100000);

        profile.setContactType(type);
        profile.setNewValue(newValue);
        profile.setOtp(otp);
        profile.setExpiresAt(LocalDateTime.now().plusMinutes(OTP_VALID_MINUTES));
        //profile.setUsed(false);
        profileRepository.save(profile);

        log.info(" OTP for profile {} ({}): {}", profileId, type, profile.getOtp());

    }

    @Override
    @Transactional
    public void verifyOtp(Long profileId, VerifyContactRequest request){

        Profile profile = findActiveProfile(profileId);

        if (profile.getOtp() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, " No pending change to verify");
        }

        if (LocalDateTime.now().isAfter(profile.getExpiresAt())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST," OTP Expire generate new one");
        }

        if(!profile.getOtp().equals(request.getOtp())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, " !Oops Invalid OTP");

        }

        if (profile.getContactType() == ContactType.EMAIL) {
            profile.setEmail(profile.getNewValue());
        } else {
            profile.setMobileNumber(profile.getNewValue());
        }

        //profile.setUsed(true);
        profile.setOtp(null);
        profile.setNewValue(null);
        profile.setExpiresAt(null);
        profile.setContactType(null);
        profileRepository.save(profile);
    }

    private Profile findProfile(Long profileId) {
        return profileRepository.findById(profileId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, " Profile not found: " + profileId));
    }
    private Profile findActiveProfile(Long profileId) {
        Profile profile = findProfile(profileId);
        if (profile.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, " Account is not active");
        }
        return profile;
    }

    private ProfileResponse response(Profile p) {
        return ProfileResponse.builder()
                .userProfileId(p.getUserProfileId())
                .fullName(p.getFullName())
                .mobileNumber(p.getMobileNumber())
                .email(p.getEmail())
                .accountStatus(p.getAccountStatus())
                .build();
    }

    @Override
    @Transactional
    public ProfileResponse deactivate(Long profileId) {
        Profile profile = findProfile(profileId);
        profile.setAccountStatus(AccountStatus.DEACTIVATED);
        return response(profileRepository.save(profile));
    }

    @Override
    @Transactional
    public void delete(Long profileId) {
        Profile profile = findProfile(profileId);
        profile.setAccountStatus(AccountStatus.DELETION_REQUESTED);
        profile.setDeletionRequestedAt(LocalDateTime.now());
        profileRepository.save(profile);
    }

}


