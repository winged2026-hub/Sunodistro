package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.dto.response.DistributionResponse;
import winged.application.sunodistro.entity.Distribution;
import winged.application.sunodistro.entity.Release;
import winged.application.sunodistro.mapper.DistributionMapper;
import winged.application.sunodistro.repository.DistributionRepository;
import winged.application.sunodistro.repository.ReleaseRepository;
import winged.application.sunodistro.service.DistributionService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DistributionServiceImpl implements DistributionService {

    private final DistributionRepository distributionRepository;
    private final ReleaseRepository releaseRepository;

    private final List<String> platforms = Arrays.asList(
            "Spotify",
            "Apple Music",
            "Amazon Music",
            "YouTube Music",
            "TikTok",
            "JioSaavn"
    );

    @Override
    public void distributeRelease(Long releaseId) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));

        for(String platform : platforms){
            Distribution distribution = Distribution.builder()
                    .platform(platform)
                    .status("PENDING")
                    .submittedAt(LocalDateTime.now())
                    .release(release)
                    .build();
            distributionRepository.save(distribution);
        }

        release.setStatus("SUBMITTED");
        releaseRepository.save(release);
    }

    @Override
    public List<DistributionResponse> getDistributionStatus(Long releaseId) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));

        return distributionRepository.findByRelease(release)
                .stream()
                .map(DistributionMapper::toResponse)
                .collect(Collectors.toList());
    }
}