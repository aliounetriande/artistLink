package com.aliounetri.artistlink.artist;

import com.aliounetri.artistlink.artist.dto.ArtistResponse;
import com.aliounetri.artistlink.artist.dto.CreateArtistRequest;
import com.aliounetri.artistlink.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistService {

    private final ArtistRepository artistRepository;

    @Transactional(readOnly = true)
    public List<ArtistResponse> getAllArtists() {
        return artistRepository.findAll()
                .stream()
                .map(ArtistResponse::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public ArtistResponse getArtistBySlug(String slug) {
        Artist artist = artistRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Artiste non trouvé avec le slug: " + slug
                ));
        return new ArtistResponse(artist);
    }

    @Transactional
    public ArtistResponse createArtist(CreateArtistRequest request) {
        if (artistRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException(
                    "Ce slug est déjà utilisé: " + request.getSlug()
            );
        }

        Artist artist = new Artist();
        artist.setName(request.getName());
        artist.setSlug(request.getSlug());
        artist.setBio(request.getBio());
        artist.setGenre(request.getGenre());
        artist.setAvatarUrl(request.getAvatarUrl());

        Artist saved = artistRepository.save(artist);
        return new ArtistResponse(saved);
    }
}
