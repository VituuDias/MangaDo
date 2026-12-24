package dev.vituudias.mangado.dto.request;

import dev.vituudias.mangado.enums.MangaType;
import dev.vituudias.mangado.enums.PublicationStatus;
import dev.vituudias.mangado.enums.ReadingStatus;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record MangaRequest(Long malId,
                           @NotBlank(message = "Título é obrigatório") String title,
                           String author,
                           @Positive Integer releaseYear,
                           @Size(max = 500) String coverUrl,
                           @NotNull MangaType type,
                           PublicationStatus publicationStatus,
                           @NotNull ReadingStatus readingStatus,
                           @Positive Integer totalChapters,
                           @PositiveOrZero BigDecimal lastChapterRead,
                           @Min(0) @Max(10) Integer rating,
                           String notes) {
}
