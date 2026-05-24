package winged.application.sunodistro.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DistributionResponse {

    private Long id;

    private String platform;

    private String status;

}