package com.exercises.musicapp.controller;

import com.exercises.musicapp.model.Song;
import com.exercises.musicapp.service.SongService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/artists/{artistId}/albums/{albumId}/songs")

public class SongController {
    private final SongService songService;

    public SongController(SongService songService){
        this.songService = songService;
    }

    @GetMapping()
    public List<Song> getSongs(@PathVariable Long artistId, @PathVariable Long albumId) {
        return songService.getAllSongs(artistId, albumId);
    }
    
}
