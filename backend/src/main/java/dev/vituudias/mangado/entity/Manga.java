package dev.vituudias.mangado.entity;

import dev.vituudias.mangado.enums.MangaType;
import dev.vituudias.mangado.enums.PublicationStatus;
import dev.vituudias.mangado.enums.ReadingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "mangas", uniqueConstraints =
@UniqueConstraint(columnNames = {"user_id", "mal_id"}))
@Getter
@Setter
public class Manga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long malId; // null se cadastrado manualmente
    @Column(nullable = false)
    private String title;
    private String author;
    private Integer releaseYear;
    @Column(length = 500)
    private String coverUrl;

    @Enumerated(EnumType.STRING)
    private MangaType type;
    @Enumerated(EnumType.STRING)
    private PublicationStatus publicationStatus;
    @Enumerated(EnumType.STRING)
    private ReadingStatus readingStatus;

    private Integer totalChapters;
    private BigDecimal lastChapterRead;
    private Integer rating;          // 0 a 10
    @Column(columnDefinition = "TEXT")
    private String notes;

    private LocalDateTime lastReadAt;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @ManyToMany
    @JoinTable(name = "manga_genres"
        ,joinColumns = @JoinColumn(name="manga_id")
        ,inverseJoinColumns = @JoinColumn(name="genre_id"))
    private Set<Genre> genres = new HashSet<>();


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
