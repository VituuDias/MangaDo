package dev.vituudias.mangado.controller;

import dev.vituudias.mangado.config.JWTUserData;
import dev.vituudias.mangado.dto.request.MangaRequest;
import dev.vituudias.mangado.dto.response.MangaResponse;
import dev.vituudias.mangado.services.MangaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manga")
public class MangaController {

    private final MangaService mangaService;

    public MangaController(MangaService mangaService){
        this.mangaService = mangaService;
    }

    @GetMapping()
    public List<MangaResponse> findAll(@AuthenticationPrincipal JWTUserData user){
        return mangaService.findAllByUserId(user.userId());
    }

    @GetMapping("/{id}")
    public MangaResponse findByIdAndUserId(@PathVariable Long id, @AuthenticationPrincipal JWTUserData user){
        return mangaService.findByIdAndUserId(id, user.userId());
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public MangaResponse create(@Valid @RequestBody MangaRequest request, @AuthenticationPrincipal JWTUserData user){
        return mangaService.create(request, user.userId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @AuthenticationPrincipal JWTUserData user){
        mangaService.deletarManga(id, user.userId());
    }

}
