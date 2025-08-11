package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.profile.ChangePasswordRequest;
import in.cts.genc.iba.dto.profile.ProfileResponse;
import in.cts.genc.iba.dto.profile.UpdateProfileRequest;
import in.cts.genc.iba.entity.UserProfile;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.exception.ValidationException;
import in.cts.genc.iba.repository.UserProfileRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileResponse getUserProfile() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElse(createDefaultProfile(user));

        return ProfileResponse.builder()
                .id(profile.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(profile.getFirstName())
                .lastName(profile.getLastName())
                .dateOfBirth(profile.getDateOfBirth())
                .phoneNumber(profile.getPhoneNumber())
                .addressLine1(profile.getAddressLine1())
                .addressLine2(profile.getAddressLine2())
                .city(profile.getCity())
                .state(profile.getState())
                .postalCode(profile.getPostalCode())
                .country(profile.getCountry())
                .occupation(profile.getOccupation())
                .annualIncome(profile.getAnnualIncome())
                .profilePictureUrl(profile.getProfilePictureUrl())
                .createdAt(profile.getCreatedAt())
                .updatedAt(profile.getUpdatedAt())
                .build();
    }

    public ProfileResponse updateProfile(UpdateProfileRequest request) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElse(createDefaultProfile(user));

        // Update profile fields
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setPhoneNumber(request.getPhoneNumber());
        profile.setAddressLine1(request.getAddressLine1());
        profile.setAddressLine2(request.getAddressLine2());
        profile.setCity(request.getCity());
        profile.setState(request.getState());
        profile.setPostalCode(request.getPostalCode());
        profile.setCountry(request.getCountry());
        profile.setOccupation(request.getOccupation());
        profile.setAnnualIncome(request.getAnnualIncome());
        profile.setUpdatedAt(LocalDateTime.now());

        UserProfile savedProfile = userProfileRepository.save(profile);

        return ProfileResponse.builder()
                .id(savedProfile.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(savedProfile.getFirstName())
                .lastName(savedProfile.getLastName())
                .dateOfBirth(savedProfile.getDateOfBirth())
                .phoneNumber(savedProfile.getPhoneNumber())
                .addressLine1(savedProfile.getAddressLine1())
                .addressLine2(savedProfile.getAddressLine2())
                .city(savedProfile.getCity())
                .state(savedProfile.getState())
                .postalCode(savedProfile.getPostalCode())
                .country(savedProfile.getCountry())
                .occupation(savedProfile.getOccupation())
                .annualIncome(savedProfile.getAnnualIncome())
                .profilePictureUrl(savedProfile.getProfilePictureUrl())
                .createdAt(savedProfile.getCreatedAt())
                .updatedAt(savedProfile.getUpdatedAt())
                .build();
    }

    public void changePassword(ChangePasswordRequest request) {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new ValidationException("New password and confirmation do not match");
        }

        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new ValidationException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        usersRepository.save(user);
    }

    private UserProfile createDefaultProfile(Users user) {
        return UserProfile.builder()
                .id(java.util.UUID.randomUUID().toString())
                .user(user)
                .firstName("") // Will be updated by user
                .lastName("")  // Will be updated by user
                .build();
    }
}
