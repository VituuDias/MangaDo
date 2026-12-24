package dev.vituudias.mangado.dto.response;

import dev.vituudias.mangado.entity.Genre;
import dev.vituudias.mangado.entity.Manga;
import dev.vituudias.mangado.enums.MangaType;
import dev.vituudias.mangado.enums.PublicationStatus;
import dev.vituudias.mangado.enums.ReadingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

public record MangaResponse(
        Long id,
        Long malId,
        String title,
        String author,
        Integer releaseYear,
        String coverUrl,
        MangaType type,
        PublicationStatus publicationStatus,
        ReadingStatus readingStatus,
        Integer totalChapters,
        BigDecimal lastChapterRead,
        Integer rating,
        String notes,
        Set<String> genres,
        LocalDateTime lastReadAt,
        LocalDateTime createdAt) {

    public static MangaResponse from(Manga manga) {
        return new MangaResponse(
                manga.getId(),
                manga.getMalId(),
                manga.getTitle(),
                manga.getAuthor(),
                manga.getReleaseYear(),
                manga.getCoverUrl(),
                manga.getType(),
                manga.getPublicationStatus(),
                manga.getReadingStatus(),
                manga.getTotalChapters(),
                manga.getLastChapterRead(),
                manga.getRating(),
                manga.getNotes(),
                manga.getGenres().stream()
                        .map(Genre::getName)
                        .collect(Collectors.toSet()),
                manga.getLastReadAt(),
                manga.getCreatedAt());
    }
}
