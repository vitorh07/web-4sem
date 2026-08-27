package com.senai.music.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.senai.music.entities.Musics;
import com.senai.music.services.MusicsService;

@RestController
@RequestMapping("/musics")
public class MusicsControllers {

    private final MusicsService musicsService;

    public MusicsControllers(MusicsService musicsService) {
        this.musicsService = musicsService;
    }

    @GetMapping
    public List<Musics> getWithFilters(
        @RequestParam(required = false) String titulo,
        @RequestParam(required = false) String estilo,
        @RequestParam(required = false) String artista,
        @RequestParam(required = false) String album,
        @RequestParam(required = false) Integer duracaoMenor,
        @RequestParam(required = false) Integer duracaoMaior)
        {

            return musicsService.getMusicsWithFilters(titulo, estilo, artista, album, duracaoMenor, duracaoMaior);
        }

    @PostMapping
    public void saveMusics(@RequestBody Musics musics) {
        musicsService.saveMusics(musics);
    }

    @DeleteMapping("/{id}")
    public void deleteById(Long id) {
        musicsService.deleteById(id);
    }

    @PutMapping("/{id}")
    public void updateMusics(@RequestBody Musics musics) {
        musicsService.updateMusics(musics);
    }

    @GetMapping("/{id}")
    public void getMusicById(Long id) {
        musicsService.getMusicById(id);
    }

}
