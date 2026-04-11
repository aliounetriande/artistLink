package com.aliounetri.artistlink.link.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateLinkRequest {

    @Size(max = 100)
    private String title;

    @Size(max = 500)
    private String url;

    private String platform;

    private Integer position;
}
