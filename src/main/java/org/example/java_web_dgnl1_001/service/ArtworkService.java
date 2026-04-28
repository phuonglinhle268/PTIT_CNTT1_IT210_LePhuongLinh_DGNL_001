package org.example.java_web_dgnl1_001.service;

import org.example.java_web_dgnl1_001.model.Artwork;
import org.example.java_web_dgnl1_001.repository.ArtworkRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ArtworkService {
    Page<Artwork> getAll(String keyword, Pageable pageable);

    void save(Artwork artwork);

    Artwork findById(Long id);

    void delete(Long id);
}
