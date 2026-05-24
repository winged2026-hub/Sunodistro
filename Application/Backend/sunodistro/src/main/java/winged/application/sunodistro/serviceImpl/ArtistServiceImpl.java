package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.config.FileUploadUtil;
import winged.application.sunodistro.dto.requests.ArtistRequest;
import winged.application.sunodistro.dto.response.ArtistResponse;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.User;
import winged.application.sunodistro.entity.UserSubscription;
import winged.application.sunodistro.mapper.ArtistMapper;
import winged.application.sunodistro.repository.ArtistRepository;
import winged.application.sunodistro.repository.UserRepository;
import winged.application.sunodistro.repository.UserSubscriptionRepository;
import winged.application.sunodistro.service.ArtistService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtistServiceImpl implements ArtistService {

    private final ArtistRepository artistRepository;
    private final UserRepository userRepository;
    private final UserSubscriptionRepository subscriptionRepository;

    @Override
    public ArtistResponse createArtist(Long userId, ArtistRequest request, MultipartFile image) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserSubscription subscription = subscriptionRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Subscription required"));

        Integer maxArtists = subscription.getPlan().getMaxArtists();

        List<Artist> existingArtists = artistRepository.findByUser(user);

        if(maxArtists != -1 && existingArtists.size() >= maxArtists){
            throw new RuntimeException("Artist limit reached for your plan");
        }

        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            imagePath = FileUploadUtil.saveFile(image);
        }

        Artist artist = Artist.builder()
                .name(request.getName())
                .imageUrl(imagePath)
                .email(request.getEmail())
                .links(request.getLinks())
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        artistRepository.save(artist);
        return ArtistMapper.toResponse(artist);
    }

    @Override
    public ArtistResponse updateArtist(Long artistId, ArtistRequest request, MultipartFile image) {
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
        // Partial Update (only if field is provided)
        if (request.getName() != null && !request.getName().trim().isEmpty()) {
            artist.setName(request.getName());
        }
        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            artist.setEmail(request.getEmail());
        }
        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            imagePath = FileUploadUtil.saveFile(image);
            artist.setImageUrl(imagePath);
        }
        Artist updatedArtist = artistRepository.save(artist);
        return ArtistMapper.toResponse(updatedArtist);
    }

    @Override
    public List<ArtistResponse> getAllArtistsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return artistRepository.findByUser(user)
                .stream()
                .map(ArtistMapper::toResponse)
                .toList();
    }

    @Override
    public List<ArtistResponse> getAllArtists() {
        return artistRepository.findAll()
                .stream()
                .map(ArtistMapper::toResponse)
                .toList();
    }

    @Override
    public ArtistResponse getArtist(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
        return ArtistMapper.toResponse(artist);
    }

    @Override
    public void deactivateArtist(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
        artist.setActive(false);
        artist.setUpdatedAt(LocalDateTime.now());
        artistRepository.save(artist);
    }

    @Override
    public void activateArtist(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
        artist.setActive(true);
        artist.setUpdatedAt(LocalDateTime.now());
        artistRepository.save(artist);
    }

    @Override
    public void deleteArtist(Long id) {
        if (!artistRepository.existsById(id)) {
            throw new RuntimeException("Artist not found");
        }
        artistRepository.deleteById(id);
    }
}
