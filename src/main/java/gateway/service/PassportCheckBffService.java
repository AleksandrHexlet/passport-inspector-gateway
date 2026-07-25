package gateway.service;

import gateway.client.PassportInspectorClient;
import gateway.model.BatchCheckResultDto;
import gateway.model.CheckInitResponseDto;
import gateway.model.SingleCheckRequestDto;
import gateway.model.SingleCheckResultDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PassportCheckBffService {
    private final PassportInspectorClient passportInspectorClient; // КОНТРОЛЛЕР НАИЗНАНКУ

    public CheckInitResponseDto initSingleCheck(SingleCheckRequestDto request) {
        return passportInspectorClient.initSingleCheck(request);
    }

    public SingleCheckResultDto getSingleCheckResult(UUID jobId) {
        return passportInspectorClient.getSingleCheckResult(jobId);
    }

    public CheckInitResponseDto initBatchCheck(MultipartFile file) {
        return passportInspectorClient.initBatchCheck(file);
    }

    public BatchCheckResultDto getBatchCheckResult(UUID jobId) {
        return passportInspectorClient.getBatchCheckResult(jobId);
    }
}