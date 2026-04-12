package com.aliounetri.artistlink.link;

import com.aliounetri.artistlink.analytics.AnalyticsService;
import com.aliounetri.artistlink.artist.Artist;
import com.aliounetri.artistlink.artist.ArtistRepository;
import com.aliounetri.artistlink.common.exception.ResourceNotFoundException;
import com.aliounetri.artistlink.common.response.PageResponse;
import com.aliounetri.artistlink.link.dto.CreateLinkRequest;
import com.aliounetri.artistlink.link.dto.LinkResponse;
import com.aliounetri.artistlink.link.dto.UpdateLinkRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LinkService {

    private final LinkRepository linkRepository;
    private final ArtistRepository artistRepository;
    private final AnalyticsService analyticsService;

    @Transactional(readOnly = true)
    public PageResponse<LinkResponse> getLinksByArtist(Long artistId, Pageable pageable) {
        Page<LinkResponse> page = linkRepository
                .findByArtistIdOrderByPositionAsc(artistId, pageable)
                .map(link -> new LinkResponse(
                        link,
                        analyticsService.getClickCount(link.getId())
                ));
        return new PageResponse<>(page);
    }

    @Transactional
    public LinkResponse createLink(CreateLinkRequest request) {
        Artist artist = artistRepository.findById(request.getArtistId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Artiste non trouvé avec l'id: " + request.getArtistId()
                ));

        if (linkRepository.existsByArtistIdAndUrl(request.getArtistId(), request.getUrl())) {
            throw new IllegalArgumentException("Ce lien existe déjà pour cet artiste");
        }

        Link link = new Link();
        link.setArtist(artist);
        link.setTitle(request.getTitle());
        link.setUrl(request.getUrl());
        link.setPlatform(request.getPlatform());
        link.setPosition(request.getPosition());

        Link saved = linkRepository.save(link);
        return new LinkResponse(saved, 0L);
    }

    @Transactional
    public LinkResponse registerClick(Long linkId) {
        Link link = linkRepository.findById(linkId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Lien non trouvé avec l'id: " + linkId
                ));

        analyticsService.incrementClick(linkId);
        long newCount = analyticsService.getClickCount(linkId);

        return new LinkResponse(link, newCount);
    }

    @Transactional
    public LinkResponse updateLink(Long linkId, UpdateLinkRequest request) {
        Link link = linkRepository.findById(linkId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Lien non trouvé avec l'id: " + linkId
                ));

        if (request.getTitle() != null) link.setTitle(request.getTitle());
        if (request.getUrl() != null) link.setUrl(request.getUrl());
        if (request.getPlatform() != null) link.setPlatform(request.getPlatform());
        if (request.getPosition() != null) link.setPosition(request.getPosition());

        Link saved = linkRepository.save(link);
        return new LinkResponse(saved, analyticsService.getClickCount(linkId));
    }

    @Transactional
    public void deleteLink(Long linkId) {
        if (!linkRepository.existsById(linkId)) {
            throw new ResourceNotFoundException("Lien non trouvé avec l'id: " + linkId);
        }
        linkRepository.deleteById(linkId);
        analyticsService.deleteClickCount(linkId);
    }
}
