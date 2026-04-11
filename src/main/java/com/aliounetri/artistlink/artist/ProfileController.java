package com.aliounetri.artistlink.artist;

import com.aliounetri.artistlink.artist.dto.PublicProfileResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
@Tag(name = "Profile", description = "Profil public des artistes")
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping("/{slug}")
    @Operation(summary = "Récupérer le profil public d'un artiste")
    public ResponseEntity<PublicProfileResponse> getPublicProfile(
            @PathVariable String slug) {
        return ResponseEntity.ok(profileService.getPublicProfile(slug));
    }
}
