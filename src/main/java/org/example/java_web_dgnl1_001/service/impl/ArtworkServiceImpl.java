package org.example.java_web_dgnl1_001.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.java_web_dgnl1_001.model.Artwork;
import org.example.java_web_dgnl1_001.repository.ArtworkRepository;
import org.example.java_web_dgnl1_001.service.ArtworkService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements ArtworkService {
    private final ArtworkRepository repository;

    @Override
    public Page<Artwork> getAll(String keyword, Pageable pageable){

        if (keyword != null && !keyword.isEmpty()){
            return repository
                    .findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase
                            (keyword, keyword, pageable);
        }
        return repository.findAll(pageable);
    }

    @Override
    public void save(Artwork artwork){
        repository.save(artwork);
    }

    @Override
    public Artwork findById(Long id){
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Long id){
        repository.deleteById(id);
    }
}
