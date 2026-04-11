package com.aliounetri.artistlink.artist.dto;

import com.aliounetri.artistlink.link.dto.PublicLinkResponse;
import lombok.Getter;

import java.util.List;

@Getter
public class PublicProfileResponse {

    private final String name;
    private final String slug;
    private final String bio;
    private final String genre;
    private final String avatarUrl;
    private final List<PublicLinkResponse> links;

    public PublicProfileResponse(
            ArtistResponse artist,
            List<PublicLinkResponse> links) {
        this.name = artist.getName();
        this.slug = artist.getSlug();
        this.bio = artist.getBio();
        this.genre = artist.getGenre();
        this.avatarUrl = artist.getAvatarUrl();
        this.links = links;
    }
}
