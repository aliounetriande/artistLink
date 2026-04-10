package com.aliounetri.artistlink.artist.dto;

import com.aliounetri.artistlink.artist.Artist;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ArtistResponse {

    private final Long id;
    private final String name;
    private final String slug;
    private final String bio;
    private final String genre;
    private final String avatarUrl;
    private final LocalDateTime createdAt;

    public ArtistResponse(Artist artist) {
        this.id = artist.getId();
        this.name = artist.getName();
        this.slug = artist.getSlug();
        this.bio = artist.getBio();
        this.genre = artist.getGenre();
        this.avatarUrl = artist.getAvatarUrl();
        this.createdAt = artist.getCreatedAt();
    }
}
