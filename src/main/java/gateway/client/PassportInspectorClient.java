package gateway.client;

import gateway.config.PassportInspectorFeignConfig;
import gateway.model.BatchCheckResultDto;
import gateway.model.CheckInitResponseDto;
import gateway.model.SingleCheckRequestDto;
import gateway.model.SingleCheckResultDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

// ОН 1 - ФОРМИРУЕТ, 2 - ОТПРАВЛЯЕТ, 3 - ДОЖИДАЕТСЯ ОТВЕТ, 4 - ВОЗРАЩАЕТ РЕЗУЛЬТАТ
@FeignClient(
        name = "passport-inspector-client",
        url = "${passport-inspector.client.url}", // АДРЕС ХОСТА И ПОРТ
        configuration = PassportInspectorFeignConfig.class
)
public interface PassportInspectorClient {
    @PostMapping(
            value = "/v1/internal/validation/smev/4/clients/check",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    CheckInitResponseDto initSingleCheck(@RequestBody SingleCheckRequestDto request);

    @GetMapping(
            value = "/v1/internal/validation/smev/4/clients/check/{jobId}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    SingleCheckResultDto getSingleCheckResult(@PathVariable("jobId") UUID jobId);

    @PostMapping(
            value = "/v1/internal/validation/smev/4/clients/check/batch",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    CheckInitResponseDto initBatchCheck(@RequestPart("inputFile") MultipartFile file);

    @GetMapping(
            value = "/v1/internal/validation/smev/4/clients/check/batch/{jobId}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    BatchCheckResultDto getBatchCheckResult(@PathVariable("jobId") UUID jobId);
}