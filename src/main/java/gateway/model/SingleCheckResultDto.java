package gateway.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import gateway.model.type.CheckStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SingleCheckResultDto {
    private CheckStatus checkStatus;
    private String extId;
}
