package com.aitasker.expert.service.impl;

import com.aitasker.exception.ResourceNotFoundException;
import com.aitasker.expert.entity.Attachment;
import com.aitasker.expert.repository.AttachmentRepository;
import com.aitasker.expert.service.FileStorageService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.UUID;
import com.aitasker.security.file.FileSecurityService;


@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final AttachmentRepository attachmentRepository;
    private final FileSecurityService fileSecurityService;
    private final Path rootLocation = Paths.get("uploads").toAbsolutePath().normalize();

    // Khoi tao thu muc uploads neu chua ton tai
    public FileStorageServiceImpl(AttachmentRepository attachmentRepository, FileSecurityService fileSecurityService) {
        this.attachmentRepository = attachmentRepository;
        this.fileSecurityService = fileSecurityService;
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Không thể khởi tạo thư mục lưu trữ file hệ thống!");
        }
    }

    // Kiem tra file, luu vat ly bang ten UUID va ghi metadata vao DB
    @Override
    public Attachment uploadFile(MultipartFile file, Long currentUserId, Long relatedProjectId) {
        fileSecurityService.validateFile(file);
        try {
            if (file.isEmpty()) {
                throw new RuntimeException("File tải lên không hợp lệ hoặc trống!");
            }
            // Bo duong dan thu muc (tranh path traversal) va gan UUID tranh trung ten
            String safeOriginalName = Paths.get(file.getOriginalFilename()).getFileName().toString();
            String uniqueFileName = UUID.randomUUID().toString() + "_" + safeOriginalName;
            Path destinationFile = this.rootLocation.resolve(uniqueFileName).normalize().toAbsolutePath();
            if (!destinationFile.getParent().equals(this.rootLocation)) {
                throw new IllegalArgumentException("Tên file tải lên không hợp lệ!");
            }

            Files.copy(file.getInputStream(), destinationFile, StandardCopyOption.REPLACE_EXISTING);

            Attachment attachment = Attachment.builder()
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .filePath(destinationFile.toString())
                    .fileSize(file.getSize())
                    .uploadedBy(currentUserId)
                    .relatedProjectId(relatedProjectId)
                    .build();

            return attachmentRepository.save(attachment);
        } catch (IOException e) {
            throw new RuntimeException("Lỗi hệ thống khi lưu trữ file vật lý!", e);
        }
    }

    // Kiem tra quyen tai va tra ve tai nguyen file tu thu muc uploads
    @Override
    public Resource downloadFile(Long fileId) {
        // KI-33: tra ve 404 Not Found thay vi 500 khi tep tin khong ton tai
        Attachment attachment = attachmentRepository.findById(fileId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tệp tin yêu cầu trong hệ thống!"));

        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof com.aitasker.security.userdetails.CustomUserDetails userDetails) {
            com.aitasker.user.entity.User currentUser = userDetails.getUser();
            fileSecurityService.checkDownloadAccess(attachment, currentUser);
        } else {
            throw new org.springframework.security.access.AccessDeniedException("Yêu cầu đăng nhập để truy cập tệp tin!");
        }

        try {
            Path file = Paths.get(attachment.getFilePath());
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                // KI-33: tra ve 404 Not Found thay vi 500 khi tep tin khong ton tai tren o dia
                throw new ResourceNotFoundException("Tập tin không tồn tại trên hệ thống lưu trữ vật lý!");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Đường dẫn tệp tin không hợp lệ!", e);
        }
    }

    // Kiem tra chu so huu, xoa file vat ly roi xoa ban ghi DB
    @Override
    public void deleteFile(Long fileId, Long currentUserId) {
        Attachment attachment = attachmentRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tệp tin cần xóa!"));

        // Chi nguoi tai len moi duoc phep xoa tep
        if (!attachment.getUploadedBy().equals(currentUserId)) {
            throw new RuntimeException("Bạn không có quyền xóa tệp tin của người khác!");
        }

        try {
            Path file = Paths.get(attachment.getFilePath());
            Files.deleteIfExists(file);

            attachmentRepository.delete(attachment);
        } catch (IOException e) {
            throw new RuntimeException("Lỗi hệ thống khi dọn dẹp file vật lý!", e);
        }
    }
}