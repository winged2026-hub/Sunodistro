package winged.application.sunodistro.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.dto.response.DistributionResponse;
import winged.application.sunodistro.service.DistributionService;

import java.util.List;

@RestController
@RequestMapping("/api/distribution")
@RequiredArgsConstructor
public class DistributionController {

    private final DistributionService distributionService;

    @PostMapping("/submit")
    public String distribute(@RequestParam Long releaseId){

        distributionService.distributeRelease(releaseId);

        return "Release submitted to distribution platforms";
    }

    @GetMapping("/status")
    public List<DistributionResponse> getStatus(@RequestParam Long releaseId){

        return distributionService.getDistributionStatus(releaseId);
    }
}