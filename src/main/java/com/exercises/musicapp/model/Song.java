package com.exercises.musicapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data                   // generates getters, setters, toString, equals, hashCode
@AllArgsConstructor     // generates constructor with all fields
@NoArgsConstructor      // generates empty constructor
@Builder                // allows builder pattern
public class Song {
    private Long id;
    private String title;
}
