package winged.application.sunodistro.service;


import winged.application.sunodistro.dto.response.DistributionResponse;

import java.util.List;

public interface DistributionService {

    void distributeRelease(Long releaseId);

    List<DistributionResponse> getDistributionStatus(Long releaseId);

}
