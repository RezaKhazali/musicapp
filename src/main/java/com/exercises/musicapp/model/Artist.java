package com.exercises.musicapp.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.util.List;

@Data                   // generates getters, setters, toString, equals, hashCode
@AllArgsConstructor     // generates constructor with all fields
@NoArgsConstructor      // generates empty constructor
@Builder                // allows builder pattern
public class Artist {
    private Long id;
    private String name;
    private List<Album> albums;
}
