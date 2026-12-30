package com.aitasker.admin.controller;

import com.aitasker.admin.service.AdminJobService;
import com.aitasker.audit.service.AuditLogService;
import com.aitasker.common.response.ApiResponse;
import com.aitasker.common.response.PageResponse;
import com.aitasker.job.dto.JobPostResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/jobs")
@RequiredArgsConstructor
public class AdminJobController {

    private final AdminJobService adminJobService;
    private final AuditLogService auditLogService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<PageResponse<JobPostResponse>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return ApiResponse.success(adminJobService.getAllJobs(page, size));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> deleteJob(@PathVariable Long id,
            Authentication authentication,
            HttpServletRequest httpRequest){
        adminJobService.deleteJob(id);
        auditLogService.logAdminAction("DELETE_JOB", "Xóa công việc jobId=" + id,
                authentication, httpRequest);

        return ApiResponse.success("Delete job successfully");
    }
}
