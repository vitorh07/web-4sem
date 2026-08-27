package com.senai.music.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.senai.music.entities.Musics;

import jakarta.persistence.criteria.Predicate;

public class MusicsSpecification {
    
    public static Specification<Musics> withFilters(
        String titulo, String estilo, String artista, String album, Integer duracaoMenor, Integer duracaoMaior){
            
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (titulo != null)
                predicates.add(cb.like(cb.lower(root.get("titulo")), "%" + titulo.toLowerCase() + "%"));

            if (estilo != null)
                predicates.add(cb.equal(cb.lower(root.get("estilo")), estilo.toLowerCase()));

            if (artista != null)
                predicates.add(cb.like(cb.lower(root.get("artista")), "%" + artista.toLowerCase() + "%"));

            if (album != null)
                predicates.add(cb.like(cb.lower(root.get("album")), "%" + album.toLowerCase() + "%"));

            if (duracaoMenor != null)
                predicates.add(cb.lessThan(root.get("duracao"), duracaoMenor));

            if (duracaoMaior != null)
                predicates.add(cb.greaterThan(root.get("duracao"), duracaoMaior));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
