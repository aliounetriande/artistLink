package com.aliounetri.artistlink.link.dto;

import com.aliounetri.artistlink.link.Link;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class LinkResponse {

    private final Long id;
    private final Long artistId;
    private final String title;
    private final String url;
    private final String platform;
    private final Integer position;
    private final long clickCount;
    private final LocalDateTime createdAt;

    public LinkResponse(Link link, long clickCount) {
        this.id = link.getId();
        this.artistId = link.getArtist().getId();
        this.title = link.getTitle();
        this.url = link.getUrl();
        this.platform = link.getPlatform();
        this.position = link.getPosition();
        this.clickCount = clickCount;
        this.createdAt = link.getCreatedAt();
    }
}
