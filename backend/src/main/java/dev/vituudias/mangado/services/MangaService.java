package dev.vituudias.mangado.services;

import dev.vituudias.mangado.dto.request.MangaRequest;
import dev.vituudias.mangado.dto.response.MangaResponse;
import dev.vituudias.mangado.entity.Manga;
import dev.vituudias.mangado.enums.ReadingStatus;
import dev.vituudias.mangado.repository.MangaRepository;
import dev.vituudias.mangado.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MangaService {

    private final MangaRepository mangaRepository;
    private final UserRepository userRepository;

    public MangaService(MangaRepository mangaRepository, UserRepository userRepository){
        this.mangaRepository = mangaRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<MangaResponse> findAllByUserId(Long userId){
        return mangaRepository.findAllByUserId(userId).stream()
                .map(MangaResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public MangaResponse findByIdAndUserId(Long id, Long userId){
        return mangaRepository.findByIdAndUserId(id, userId)
                .map(MangaResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Manga não encontrado!"));
    }

    public MangaResponse create(MangaRequest request, Long userId){
        if(request.malId() != null && mangaRepository.existsByUserIdAndMalId(userId, request.malId())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Essa obra já existe!");
        }

        Manga manga = new Manga();
        manga.setUser(userRepository.getReferenceById(userId));
        manga.setMalId(request.malId());
        manga.setTitle(request.title());
        manga.setLastChapterRead(request.lastChapterRead());
        manga.setRating(request.rating());
        manga.setAuthor(request.author());
        manga.setTotalChapters(request.totalChapters());
        manga.setCoverUrl(request.coverUrl());
        manga.setReleaseYear(request.releaseYear());
        manga.setType(request.type());
        manga.setPublicationStatus(request.publicationStatus());
        manga.setReadingStatus(request.readingStatus());
        manga.setNotes(request.notes());
        if (request.lastChapterRead() != null) {
            manga.setLastReadAt(LocalDateTime.now());
        }

        return MangaResponse.from(mangaRepository.save(manga));
    }

    @Transactional
    public void deletarManga(Long id, Long userId){
        Manga manga = mangaRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Manga não encontrado!"));
        mangaRepository.delete(manga);
    }

}
