package com.itdo.backend.inquiry.storage;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Component
public class InquiryFileStorage {

    // 파일 업로드 경로 지정
    private final Path filePath;
    public InquiryFileStorage(
            @Value("${app.upload-dir}") String uploadDir
    ) {
        this.filePath = Paths.get(uploadDir)
                .toAbsolutePath()
                .normalize();
    }

    // 업로드 폴더 생성
    private Path createInquiryDir() throws IOException {
        LocalDate today = LocalDate.now();
        Path dir = filePath
                .resolve("inquiries")
                .resolve(String.valueOf(today.getYear()))
                .resolve(String.format("%02d", today.getMonthValue()));
        return Files.createDirectories(dir);
    }

    // 파일 크기 검증
    private static final long MAX_FILE_SIZE = 10L * 1024 * 1024;
    private void validateFileSize(MultipartFile file) {
        if(file.getSize() > MAX_FILE_SIZE) {
            throw new BusinessException(ErrorCode.FILE_TOO_LARGE);
        }
    }

    // 확장자 검사
    private static final Set<String> FILE_EXTENSIONS = Set.of("pdf", "doc", "docx", "ppt", "pptx", "hwp", "hwpx", "zip", "jpg", "jpeg" , "png");

    private void validateExtension(MultipartFile file) {
        String originalName = file.getOriginalFilename();

        if(originalName == null || !originalName.contains(".")) {
            throw new BusinessException(ErrorCode.INVALID_FILE);
        }

        String extension = originalName
                .substring(originalName.lastIndexOf('.')+1)
                .toLowerCase(Locale.ROOT);

        if(!FILE_EXTENSIONS.contains(extension)) {
            throw new BusinessException(ErrorCode.INVALID_FILE);
        }
    }

    // MIME 타입 검사
    private static final Set<String> FILE_CONTENT_TYPES = Set.of(
            "application/pdf",
            "application/msword",
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
            "application/vnd.ms-powerpoint",
            "application/vnd.openxmlformats-officedocument.presentationml.presentation",
            "application/zip",
            "image/jpeg",
            "image/jpg",
            "image/png"
    );

    private void validateContentType(MultipartFile file) {
        String contentType = file.getContentType();

        if(contentType == null || !FILE_CONTENT_TYPES.contains(contentType)) {
            throw new BusinessException(ErrorCode.INVALID_FILE);
        }
    }

    // 파일 업로드
    public Path store(MultipartFile file) throws IOException {
        if(file == null || file.isEmpty()) {
            throw new BusinessException(ErrorCode.INVALID_FILE);
        }

        validateFileSize(file);
        validateExtension(file);
        validateContentType(file);

        Path directory = createInquiryDir();

        String originalName = file.getOriginalFilename();
        String extension = originalName.substring(originalName.lastIndexOf('.')+1)
                .toLowerCase(Locale.ROOT);

        String storedName = UUID.randomUUID().toString() + "." + extension;
        Path target = directory.resolve(storedName);

        Files.copy(file.getInputStream(), target);

        return target;
    }
}
