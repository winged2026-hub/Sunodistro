package winged.application.sunodistro.mapper;

import winged.application.sunodistro.dto.response.DistributionResponse;
import winged.application.sunodistro.entity.Distribution;

public class DistributionMapper {

    public static DistributionResponse toResponse(Distribution distribution){

        return DistributionResponse.builder()
                .id(distribution.getId())
                .platform(distribution.getPlatform())
                .status(distribution.getStatus())
                .build();
    }
}