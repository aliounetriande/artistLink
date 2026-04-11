package com.aliounetri.artistlink.link.dto;

import com.aliounetri.artistlink.link.Link;
import lombok.Getter;

@Getter
public class PublicLinkResponse {

    private final String title;
    private final String url;
    private final String platform;
    private final Integer position;
    private final long clickCount;

    public PublicLinkResponse(Link link, long clickCount) {
        this.title = link.getTitle();
        this.url = link.getUrl();
        this.platform = link.getPlatform();
        this.position = link.getPosition();
        this.clickCount = clickCount;
    }
}
