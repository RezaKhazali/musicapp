package com.exercises.musicapp.service;

import com.exercises.musicapp.model.Song;
import com.exercises.musicapp.model.Album;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class SongService {

    private final AlbumService albumService;

    public SongService(AlbumService albumService){
        this.albumService = albumService;
    }

    public List<Song> getAllSongs(Long artistId, Long albumId){
        Album album = albumService.getAlbumById(artistId, albumId);
        if (album==null) return null;
        return album.getSongs();
    }

    
}
 