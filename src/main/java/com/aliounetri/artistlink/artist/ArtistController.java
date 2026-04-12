package com.aliounetri.artistlink.artist;

import com.aliounetri.artistlink.artist.dto.ArtistResponse;
import com.aliounetri.artistlink.artist.dto.CreateArtistRequest;
import com.aliounetri.artistlink.artist.dto.UpdateArtistRequest;
import com.aliounetri.artistlink.common.response.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/artists")
@RequiredArgsConstructor
@Tag(name = "Artists", description = "Gestion des profils artistes")
public class ArtistController {

    private final ArtistService artistService;

    @GetMapping
    @Operation(summary = "Récupérer tous les artistes")
    public ResponseEntity<PageResponse<ArtistResponse>> getAllArtists(
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(artistService.getAllArtists(pageable));
    }

    @GetMapping("/{slug}")
    @Operation(summary = "Récupérer un artiste par son slug")
    public ResponseEntity<ArtistResponse> getArtistBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(artistService.getArtistBySlug(slug));
    }

    @PostMapping
    @Operation(summary = "Créer un nouvel artiste")
    public ResponseEntity<ArtistResponse> createArtist(
            @Valid @RequestBody CreateArtistRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(artistService.createArtist(request));
    }

    @PutMapping("/{artistId}")
    @Operation(summary = "Modifier un artiste")
    public ResponseEntity<ArtistResponse> updateArtist(
            @PathVariable Long artistId,
            @Valid @RequestBody UpdateArtistRequest request) {
        return ResponseEntity.ok(artistService.updateArtist(artistId, request));
    }

    @DeleteMapping("/{artistId}")
    @Operation(summary = "Supprimer un artiste et tous ses liens")
    public ResponseEntity<Void> deleteArtist(@PathVariable Long artistId) {
        artistService.deleteArtist(artistId);
        return ResponseEntity.noContent().build();
    }
}
