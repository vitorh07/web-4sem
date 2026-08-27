package com.senai.music.services;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.senai.music.entities.Musics;
import com.senai.music.repositories.MusicsRepository;

@Service
public class MusicsService {
    
    private final MusicsRepository musicsRepository;

    public  MusicsService(MusicsRepository musicsRepository) {
        this.musicsRepository = musicsRepository;
    }

    public Musics saveMusics(Musics musics){
        return  musicsRepository.save(musics);
    }

    public void deleteById(Long id){
        musicsRepository.deleteById(id);
    }

    public List<Musics> getAllMusics(){
        return musicsRepository.findAll();
    }

    public Musics updateMusics(Musics musics){
        if(musics.getId() == null || !musicsRepository.existsById(musics.getId())){
            return null;
        }
        return musicsRepository.save(musics);
    }

    public Musics getMusicById(Long id){
        return musicsRepository.findById(id).orElse(null);
    }

    public List<Musics> getMusicsWithFilters(
        String titulo, String estilo, String artista, String album, Integer duracaoMenor, Integer duracaoMaior){

            Specification<Musics> spec = MusicsSpecification.withFilters(titulo, estilo, artista, album, duracaoMenor, duracaoMaior);

            return musicsRepository.findAll(spec);
        }
}
