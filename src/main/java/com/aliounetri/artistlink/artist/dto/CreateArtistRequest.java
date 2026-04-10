package com.aliounetri.artistlink.artist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateArtistRequest {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne peut pas dépasser 100 caractères")
    private String name;

    @NotBlank(message = "Le slug est obligatoire")
    @Size(min = 3, max = 50, message = "Le slug doit faire entre 3 et 50 caractères")
    private String slug;

    @Size(max = 500, message = "La bio ne peut pas dépasser 500 caractères")
    private String bio;

    private String genre;

    private String avatarUrl;
}
