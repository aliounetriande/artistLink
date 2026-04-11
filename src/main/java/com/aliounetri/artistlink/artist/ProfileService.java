package com.aliounetri.artistlink.artist;

import com.aliounetri.artistlink.analytics.AnalyticsService;
import com.aliounetri.artistlink.artist.dto.ArtistResponse;
import com.aliounetri.artistlink.artist.dto.PublicProfileResponse;
import com.aliounetri.artistlink.common.exception.ResourceNotFoundException;
import com.aliounetri.artistlink.link.LinkRepository;
import com.aliounetri.artistlink.link.dto.PublicLinkResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ArtistRepository artistRepository;
    private final LinkRepository linkRepository;
    private final AnalyticsService analyticsService;

    @Transactional(readOnly = true)
    public PublicProfileResponse getPublicProfile(String slug) {
        Artist artist = artistRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Profil non trouvé: " + slug
                ));

        List<PublicLinkResponse> links = linkRepository
                .findByArtistIdOrderByPositionAsc(artist.getId())
                .stream()
                .map(link -> new PublicLinkResponse(
                        link,
                        analyticsService.getClickCount(link.getId())
                ))
                .toList();

        return new PublicProfileResponse(new ArtistResponse(artist), links);
    }
}
