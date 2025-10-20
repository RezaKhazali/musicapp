package com.exercises.musicapp.controller;

import com.exercises.musicapp.model.Artist;
import com.exercises.musicapp.service.ArtistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/artists")
public class ArtistController {
    private final ArtistService artistService;

    public ArtistController(ArtistService artistService){
        this.artistService = artistService;
    }

    @GetMapping
    public List<Artist> getAllArtists() {
        return artistService.getAllArtists();
    }

    @GetMapping("/{id}")
    public Artist getArtist(@PathVariable Long artistId) {
        return artistService.getArtistById(artistId);
    }
    
    

}
