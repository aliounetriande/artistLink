package com.aliounetri.artistlink.link;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LinkRepository extends JpaRepository<Link, Long> {

    List<Link> findByArtistIdOrderByPositionAsc(Long artistId);

    boolean existsByArtistIdAndUrl(Long artistId, String url);

    Page<Link> findByArtistIdOrderByPositionAsc(Long artistId, Pageable pageable);
}
