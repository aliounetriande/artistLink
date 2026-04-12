package com.aliounetri.artistlink.artist;

import com.aliounetri.artistlink.analytics.AnalyticsService;
import com.aliounetri.artistlink.artist.dto.ArtistResponse;
import com.aliounetri.artistlink.artist.dto.CreateArtistRequest;
import com.aliounetri.artistlink.artist.dto.UpdateArtistRequest;
import com.aliounetri.artistlink.common.exception.ResourceNotFoundException;
import com.aliounetri.artistlink.common.response.PageResponse;
import com.aliounetri.artistlink.link.LinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistService {

    private final ArtistRepository artistRepository;
    private final LinkRepository linkRepository;
    private final AnalyticsService analyticsService;

    @Transactional(readOnly = true)
    public PageResponse<ArtistResponse> getAllArtists(Pageable pageable) {
        Page<ArtistResponse> page = artistRepository.findAll(pageable)
                .map(ArtistResponse::new);
        return new PageResponse<>(page);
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

    @Transactional
    public ArtistResponse updateArtist(Long artistId, UpdateArtistRequest request) {
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Artiste non trouvé avec l'id: " + artistId
                ));

        if (request.getName() != null) artist.setName(request.getName());
        if (request.getSlug() != null) {
            if (artistRepository.existsBySlugAndIdNot(request.getSlug(), artistId)) {
                throw new IllegalArgumentException(
                        "Ce slug est déjà utilisé: " + request.getSlug()
                );
            }
            artist.setSlug(request.getSlug());
        }
        if (request.getBio() != null) artist.setBio(request.getBio());
        if (request.getGenre() != null) artist.setGenre(request.getGenre());
        if (request.getAvatarUrl() != null) artist.setAvatarUrl(request.getAvatarUrl());

        return new ArtistResponse(artistRepository.save(artist));
    }

    @Transactional
    public void deleteArtist(Long artistId) {
        if (!artistRepository.existsById(artistId)) {
            throw new ResourceNotFoundException(
                    "Artiste non trouvé avec l'id: " + artistId
            );
        }

        // 1. Nettoyer Redis avant la suppression PostgreSQL
        linkRepository.findByArtistIdOrderByPositionAsc(artistId)
                .forEach(link -> analyticsService.deleteClickCount(link.getId()));

        // 2. PostgreSQL cascade supprime les liens automatiquement
        artistRepository.deleteById(artistId);
    }
}
