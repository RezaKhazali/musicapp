package com.exercises.musicapp.controller;

import com.exercises.musicapp.model.Album;
import com.exercises.musicapp.service.AlbumService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/artists/{artistId}/albums")

public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService){
        this.albumService = albumService;
    }

    @GetMapping()
    public List<Album> getAlbumsByArtist(@PathVariable Long artistId) {
        return albumService.getAlbums(artistId);
    }

    @GetMapping("{albumId}")
    public Album getAlbum(@PathVariable Long artistId, @PathVariable Long albumId) {
        return albumService.getAlbumById(artistId, albumId);
    }
    
    
}
