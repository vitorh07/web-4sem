package com.senai.music.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.senai.music.entities.Musics;

public interface MusicsRepository extends JpaRepository<Musics, Long>, JpaSpecificationExecutor<Musics>{
    
}
