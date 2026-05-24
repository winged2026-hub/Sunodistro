package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.dto.response.TrackResponse;
import winged.application.sunodistro.service.TrackService;

import java.util.List;

@RestController
@RequestMapping("/api/tracks")
@RequiredArgsConstructor
public class TrackController {

    private final TrackService trackService;

//    @PostMapping("/upload")
//    public TrackResponse uploadTrack(
//            @RequestParam Long releaseId,
//            @RequestParam String title,
//            @RequestParam MultipartFile file
//    ){
//        return trackService.uploadTrack(releaseId, title, duration, file);
//    }

    @GetMapping
    public List<TrackResponse> getTracks(@RequestParam Long releaseId){
        return trackService.getTracks(releaseId);
    }
}