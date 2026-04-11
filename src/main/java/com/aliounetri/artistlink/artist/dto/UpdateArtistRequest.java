package com.aliounetri.artistlink.artist.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateArtistRequest {

    @Size(max = 100)
    private String name;

    @Size(min = 3, max = 50)
    private String slug;

    @Size(max = 500)
    private String bio;

    private String genre;

    private String avatarUrl;
}
