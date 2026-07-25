package gateway.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import gateway.model.type.CheckStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchCheckResultDto {
    private CheckStatus checkStatus;
    private List<String> data;
}