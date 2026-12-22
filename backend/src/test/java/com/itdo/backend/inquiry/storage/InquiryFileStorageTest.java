package com.itdo.backend.inquiry.storage;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InquiryFileStorageTest {

    @TempDir
    Path tempDirectory;

    // 첨부파일 저장과 날짜 폴더 자동 생성 확인
    @Test
    void storeCreatesDirectoryAndSavesFile() throws Exception {
        InquiryFileStorage storage = new InquiryFileStorage(tempDirectory.toString());
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "proposal.pdf",
                "application/pdf",
                "test-content".getBytes()
        );

        Path storedPath = storage.store(file);

        assertTrue(Files.exists(storedPath));
        assertEquals("pdf", getExtension(storedPath));
        assertTrue(storedPath.startsWith(tempDirectory.resolve("inquiries")));
        assertEquals("test-content", Files.readString(storedPath));
    }

    // 허용되지 않은 확장자 거부 확인
    @Test
    void storeRejectsInvalidExtension() {
        InquiryFileStorage storage = new InquiryFileStorage(tempDirectory.toString());
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "proposal.exe",
                "application/octet-stream",
                "test-content".getBytes()
        );

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> storage.store(file)
        );

        assertEquals(ErrorCode.INVALID_FILE, exception.getErrorCode());
    }

    // 10MB 초과 파일 거부 확인
    @Test
    void storeRejectsTooLargeFile() {
        InquiryFileStorage storage = new InquiryFileStorage(tempDirectory.toString());
        byte[] content = new byte[10 * 1024 * 1024 + 1];
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "large.pdf",
                "application/pdf",
                content
        );

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> storage.store(file)
        );

        assertEquals(ErrorCode.FILE_TOO_LARGE, exception.getErrorCode());
    }

    private String getExtension(Path path) {
        String fileName = path.getFileName().toString();
        return fileName.substring(fileName.lastIndexOf('.') + 1);
    }
}
