package winged.application.sunodistro.service;

import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.dto.response.TrackResponse;
import winged.application.sunodistro.entity.Track;

import java.util.List;

public interface TrackService {

    TrackResponse uploadTrack(Long releaseId, Track trackData , MultipartFile file);

    List<TrackResponse> getTracks(Long releaseId);

}