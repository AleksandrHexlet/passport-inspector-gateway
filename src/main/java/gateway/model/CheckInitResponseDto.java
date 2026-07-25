package gateway.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import gateway.model.type.CheckStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckInitResponseDto {
    private UUID jobId;
    private CheckStatus checkStatus;
    private String errorCause;
}