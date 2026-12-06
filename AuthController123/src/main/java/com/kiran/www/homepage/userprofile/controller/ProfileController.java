package com.kiran.www.homepage.userprofile.controller;

import com.kiran.www.homepage.userprofile.dto.ChangeContactRequest;
import com.kiran.www.homepage.userprofile.dto.ChangeMobileRequest;
import com.kiran.www.homepage.userprofile.dto.OtpRequest;
import com.kiran.www.homepage.userprofile.dto.UpdateProfileRequest;
import com.kiran.www.homepage.userprofile.dto.ProfileResponse;
import com.kiran.www.homepage.userprofile.dto.VerifyContactRequest;
import com.kiran.www.homepage.userprofile.services.ProfileService;
import com.kiran.www.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SuppressWarnings("unused")
@Builder
@RestController
@RequestMapping("api/userprofile")
@RequiredArgsConstructor
@Validated
public class ProfileController {

    private final ProfileService profileService;

    //create
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ProfileResponse>> create(@Valid @RequestBody UpdateProfileRequest request) {

        ProfileResponse response = profileService.create(request);
        ApiResponse<ProfileResponse> body = ApiResponse.<ProfileResponse>builder()
                .success(true)
                .message(" User profile created successfully")
                .data(response)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PostMapping("/{profileId}/send-login-otp")
    public ResponseEntity<String> sendLoginOtp(@RequestBody OtpRequest request) {
        profileService.sendLoginOtp(request.getIdentifier());
        return ResponseEntity.ok(" OTP sent to your email");
    }

    @PutMapping("/user/{profileId}/email/change")
    public ResponseEntity<ApiResponse<ProfileResponse>> requestEmailChange(@PathVariable Long profileId,
                                                                           @Valid @RequestBody ChangeContactRequest request) {
        ProfileResponse response = profileService.requestEmailChange(profileId, request);
        return ResponseEntity.ok(ApiResponse.success("New email updated Successfully", response));
    }


    @PutMapping("/user/{profileId}/mobile/change")
    public ResponseEntity<ApiResponse<Void>> requestMobileChange(@PathVariable Long profileId,@Valid
    @RequestBody ChangeMobileRequest request) {
        profileService.requestMobileChange(profileId, request);
        return ResponseEntity.ok(ApiResponse.success(" New Mobile updated Successfully", null));
    }

    @PostMapping("/{profileId}/verify-otp")
    public ResponseEntity<ApiResponse<Void>> verifyOtp(@PathVariable Long profileId, @Valid @RequestBody VerifyContactRequest request) {

        profileService.verifyOtp(profileId, request);

        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true)
                            .message(" OTP verified successfully").build());
    }

    //getAll
    @GetMapping("/all")
    public ApiResponse<List<ProfileResponse>> getAll(){
        List<ProfileResponse> profiles = profileService.getAll();
        return ApiResponse.<List<ProfileResponse>>builder().success(true)
                .message(" User profiles fetched successfully").data(profiles).build();
    }

    //ById
    @GetMapping("/user/{profileId}")
    public ResponseEntity<ApiResponse<ProfileResponse>> getById(@PathVariable Long profileId){
        return ResponseEntity.ok(ApiResponse.success(
                " Profile fetched successfully", profileService.getById(profileId)));
    }

    //update
    @PutMapping("/user/{profileId}")
    public ResponseEntity<ApiResponse<ProfileResponse>> update(@PathVariable Long profileId,
                                                               @RequestBody UpdateProfileRequest request){
        ProfileResponse update = profileService.update(profileId, request);
        return ResponseEntity.ok(ApiResponse.success(" Profile updated successfully", update));
    }

    //update
    @PutMapping("/user/{profileId}/deactivate")
    public ResponseEntity<ApiResponse<ProfileResponse>> deactivate(@PathVariable Long profileId) {
        return ResponseEntity.ok(ApiResponse.success(" Account deactivated. You can reactivate by logging in again",
                profileService.deactivate(profileId)));
    }

    @DeleteMapping("/user/{profileId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long profileId) {
        profileService.delete(profileId);
        return ResponseEntity.ok(ApiResponse.success(
                "   Deletion requested. Personal data will be removed after the retention period; "
                        + " order history is kept for legal records", null));

    }

}
