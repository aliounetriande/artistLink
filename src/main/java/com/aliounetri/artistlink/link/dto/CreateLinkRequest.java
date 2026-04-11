package com.aliounetri.artistlink.link.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateLinkRequest {

    @NotNull
    private Long artistId;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 100)
    private String title;

    @NotBlank(message = "L'URL est obligatoire")
    @Size(max = 500)
    private String url;

    private String platform;

    private Integer position = 0;
}
