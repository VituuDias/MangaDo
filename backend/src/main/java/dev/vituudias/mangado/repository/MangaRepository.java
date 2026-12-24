package dev.vituudias.mangado.repository;

import dev.vituudias.mangado.entity.Manga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MangaRepository extends JpaRepository<Manga, Long> {
    List<Manga> findAllByUserId(Long userId);
    Optional<Manga> findByIdAndUserId(Long id, Long UserId);
    boolean existsByUserIdAndMalId(Long userId, Long malId);
}
