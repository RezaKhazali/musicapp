package com.exercises.musicapp.service;

import com.exercises.musicapp.MusicAppApplication;
import com.exercises.musicapp.model.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

@Service
public class ArtistService {
    private List<Artist> artists = new ArrayList<>();
	private static final Logger logger = LoggerFactory.getLogger(MusicAppApplication.class);

    public ArtistService() {
        Song song1 = Song.builder().id(1L).title("We Are young").build();
        Song song2 = Song.builder().id(2L).title("We Can't Stop").build();
        Song song3 = Song.builder().id(3L).title("Hello").build();
        Song song4 = Song.builder().id(5L).title("come on").build(); 

        Album album1 = Album.builder().id(1L).title("Great Miley Cyrus").songs(Arrays.asList(song1, song2)).build();
        Album album2 = Album.builder().id(2L).title("Great Adele").songs(Arrays.asList(song3, song4)).build();

        Artist artist1 = Artist.builder().id(1L).name("Miley").albums(Arrays.asList(album1)).build();
        Artist artist2 = Artist.builder().id(2L).name("Adele").albums(Arrays.asList(album2)).build();   
        artists.add(artist1);
        artists.add(artist2);

        logger.info(artists.toString());
    }
    
    public List<Artist> getAllArtists() {
        return artists;
    }

    public Artist getArtistById(Long Id){
        logger.info("Fetching artist with id: {}", Id);
        return artists.stream()
                .filter(a->a.getId().equals(Id))
                .findFirst()
                .orElse(null);

    }

    

    
}
