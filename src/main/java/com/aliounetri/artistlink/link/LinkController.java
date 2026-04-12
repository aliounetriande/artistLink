package com.aliounetri.artistlink.link;

import com.aliounetri.artistlink.common.response.PageResponse;
import com.aliounetri.artistlink.link.dto.CreateLinkRequest;
import com.aliounetri.artistlink.link.dto.LinkResponse;
import com.aliounetri.artistlink.link.dto.UpdateLinkRequest;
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
@RequestMapping("/api/v1/links")
@RequiredArgsConstructor
@Tag(name = "Links", description = "Gestion des liens artistes")
public class LinkController {

    private final LinkService linkService;

    @GetMapping("/artist/{artistId}")
    @Operation(summary = "Récupérer tous les liens d'un artiste")
    public ResponseEntity<PageResponse<LinkResponse>> getLinksByArtist(
            @PathVariable Long artistId,
            @PageableDefault(size = 20, sort = "position") Pageable pageable) {
        return ResponseEntity.ok(linkService.getLinksByArtist(artistId, pageable));
    }

    @PostMapping
    @Operation(summary = "Créer un nouveau lien")
    public ResponseEntity<LinkResponse> createLink(@Valid @RequestBody CreateLinkRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(linkService.createLink(request));
    }

    @PostMapping("/{linkId}/click")
    @Operation(summary = "Enregistrer un clic sur un lien")
    public ResponseEntity<LinkResponse> registerClick(@PathVariable Long linkId) {
        return ResponseEntity.ok(linkService.registerClick(linkId));
    }

    @PutMapping("/{linkId}")
    @Operation(summary = "Modifier un lien")
    public ResponseEntity<LinkResponse> updateLink(
            @PathVariable Long linkId,
            @Valid @RequestBody UpdateLinkRequest request) {
        return ResponseEntity.ok(linkService.updateLink(linkId, request));
    }

    @DeleteMapping("/{linkId}")
    @Operation(summary = "Supprimer un lien")
    public ResponseEntity<Void> deleteLink(@PathVariable Long linkId) {
        linkService.deleteLink(linkId);
        return ResponseEntity.noContent().build();
    }
}
