package com.aitasker.admin.controller;

import com.aitasker.audit.service.AuditLogService;
import com.aitasker.common.response.ApiResponse;
import com.aitasker.expert.entity.ServicePackage;
import com.aitasker.expert.exception.ServicePackageNotFoundException;
import com.aitasker.expert.repository.ServicePackageRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/services")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminServiceController {

    private final ServicePackageRepository servicePackageRepository;
    private final AuditLogService auditLogService;

    @GetMapping
    public ApiResponse<List<ServicePackage>> getAll() {
        return ApiResponse.success(servicePackageRepository.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ServicePackage> getById(@PathVariable Long id) {
        return ApiResponse.success(findOrThrow(id));
    }

    @PutMapping("/{id}/approve")
    public ApiResponse<String> approve(@PathVariable Long id,
            Authentication authentication,
            HttpServletRequest httpRequest) {
        ServicePackage pack = findOrThrow(id);
        pack.setActive(true);
        servicePackageRepository.save(pack);
        auditLogService.logAdminAction("APPROVE_SERVICE", "Duyệt gói dịch vụ serviceId=" + id,
                authentication, httpRequest);
        return ApiResponse.success("Đã duyệt gói dịch vụ");
    }

    @PutMapping("/{id}/hide")
    public ApiResponse<String> hide(@PathVariable Long id,
            Authentication authentication,
            HttpServletRequest httpRequest) {
        ServicePackage pack = findOrThrow(id);
        pack.setActive(false);
        servicePackageRepository.save(pack);
        auditLogService.logAdminAction("HIDE_SERVICE", "Ẩn gói dịch vụ serviceId=" + id,
                authentication, httpRequest);
        return ApiResponse.success("Đã ẩn gói dịch vụ");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id,
            Authentication authentication,
            HttpServletRequest httpRequest) {
        findOrThrow(id);
        servicePackageRepository.deleteById(id);
        auditLogService.logAdminAction("DELETE_SERVICE", "Xóa gói dịch vụ serviceId=" + id,
                authentication, httpRequest);
        return ApiResponse.success("Đã xoá gói dịch vụ");
    }

    private ServicePackage findOrThrow(Long id) {
        return servicePackageRepository.findById(id)
                .orElseThrow(() -> new ServicePackageNotFoundException("Không tìm thấy gói dịch vụ id: " + id));
    }
}