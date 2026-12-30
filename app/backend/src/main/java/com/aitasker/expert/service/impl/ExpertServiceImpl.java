package com.aitasker.expert.service.impl;

import com.aitasker.exception.ResourceNotFoundException;
import com.aitasker.expert.dto.request.UpdateExpertProfileRequest;
import com.aitasker.expert.dto.response.ExpertProfileResponse;
import com.aitasker.expert.entity.ExpertProfile;
import com.aitasker.expert.mapper.ExpertMapper;
import com.aitasker.expert.repository.ExpertProfileRepository;
import com.aitasker.expert.service.ExpertService;
import com.aitasker.review.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ExpertServiceImpl implements ExpertService {

    private final ExpertProfileRepository expertRepository;
    private final ExpertMapper expertMapper;
    private final ReviewRepository reviewRepository;

    // Dependency Injection qua Constructor chuẩn dự án
    public ExpertServiceImpl(ExpertProfileRepository expertRepository, ExpertMapper expertMapper,
                             ReviewRepository reviewRepository) {
        this.expertRepository = expertRepository;
        this.expertMapper = expertMapper;
        this.reviewRepository = reviewRepository;
    }

    @Override
    public ExpertProfileResponse getMyProfile(Long currentUserId) {
        ExpertProfile profile = expertRepository.findByUserId(currentUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hồ sơ chuyên gia!"));
        return expertMapper.toDto(profile);
    }

    @Override
    public ExpertProfileResponse updateProfile(Long currentUserId, UpdateExpertProfileRequest request) {
        ExpertProfile profile = expertRepository.findByUserId(currentUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hồ sơ chuyên gia!"));
        
        // Cập nhật dữ liệu từ Request lên Entity dữ liệu thật
        profile.setFullName(request.getFullName());
        profile.setTitle(request.getTitle());
        profile.setSkills(request.getSkills());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setHourlyRate(request.getHourlyRate());
        
        ExpertProfile savedProfile = expertRepository.save(profile);
        return expertMapper.toDto(savedProfile);
    }

    @Override
    public java.util.List<ExpertProfileResponse> searchExpertsAdvanced(String skill, Double minRating, Integer minExperience) {
        java.util.List<com.aitasker.expert.entity.ExpertProfile> experts = expertRepository.findAll();

        Map<Long, Double> ratingsByUserId = new HashMap<>();
        if (minRating != null) {
            for (Object[] row : reviewRepository.getAverageRatingsForExperts()) {
                ratingsByUserId.put((Long) row[0], (Double) row[1]);
            }
        }

        return experts.stream()
                .filter(expert -> skill == null || skill.isBlank() ||
                        (expert.getSkills() != null && expert.getSkills().toLowerCase().contains(skill.toLowerCase())))
                .filter(expert -> minExperience == null || expert.getExperienceYears() >= minExperience)
                .filter(expert -> minRating == null ||
                        ratingsByUserId.getOrDefault(expert.getUser().getId(), 0.0) >= minRating)
                .map(expertMapper::toDto)
                .collect(java.util.stream.Collectors.toList());
    }
}