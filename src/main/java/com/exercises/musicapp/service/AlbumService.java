package com.exercises.musicapp.service;

// import com.exercises.musicapp.MusicAppApplication;
import com.exercises.musicapp.model.*;
// import lombok.extern.slf4j.Slf4j;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
// import java.util.ArrayList;
// import java.util.Arrays;

@Service
public class AlbumService {

    	// private static final Logger logger = LoggerFactory.getLogger(MusicAppApplication.class);

        private final ArtistService artistService;
        public AlbumService(ArtistService artistService){
            this.artistService = artistService;
        }

        public List<Album> getAlbums(Long artistId){
            Artist artist = artistService.getArtistById(artistId);
            if (artist==null) return null;
            return artist.getAlbums();
        }

        public Album getAlbumById(Long artistId, Long albumId){
            // Artist artist = artistService.getArtistById(artistId);
            // if (artist==null) return null;
            return getAlbums(artistId)
                    .stream()
                    .filter(a->a.getId().equals(albumId))
                    .findFirst()
                    .orElse(null);
        }

}
