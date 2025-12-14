package com.music.musicapp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Flyweight Interface
interface AlbumInfo {
    void displayInfo();
}

//Concrete Flyweight
class Album implements AlbumInfo {
    private final String albumName;
    private final String artist;
    private final String albumArtwork;

    public Album(String albumName, String artist, String albumArtwork) {
        this.albumName = albumName;
        this.artist = artist;
        this.albumArtwork = albumArtwork;
    }

    @Override
    public void displayInfo() {
        System.out.println("    Album: " + albumName + " by " + artist + " (Artwork: " + albumArtwork + ")");
    }
}

//Flyweight Factory
class AlbumFactory {
    private static final Map<String, AlbumInfo> albumCache = new HashMap<>();

    public static AlbumInfo getAlbum(String albumName, String artist, String albumArtwork) {
        String key = albumName + " by " + artist;

        if (!albumCache.containsKey(key)) {
            System.out.println("Creating new Album in memory for: " + key);
            albumCache.put(key, new Album(albumName, artist, albumArtwork));
        } else {
            System.out.println("Reusing existing Album from memory for: " + key);
        }

        return albumCache.get(key);
    }

    public static int getTotalAlbumsCreated() {
        return albumCache.size();
    }
}

class Song {
    private final String songTitle;
    private final String playlistName;
    private final AlbumInfo album;

    public Song(String songTitle, String playlistName, AlbumInfo album) {
        this.songTitle = songTitle;
        this.playlistName = playlistName;
        this.album = album;
    }

    public void play() {
        System.out.println("Playing Song: '" + songTitle + "' from Playlist: '" + playlistName + "'");
        album.displayInfo();
    }
}

public class MusicPlayer {
    public static void main(String[] args) {
        System.out.println("Starting Music Streaming Simulation");

        List<Song> currentlyPlaying = new ArrayList<>();

        String[] unpluggedSongs = {"Piyamanne", "Oya", "Obai Mamai", "Aetha Ran Wiman", "Sanda Latha"};

        for (int i = 0; i < 5; i++) {
            AlbumInfo album = AlbumFactory.getAlbum("Marians Unplugged", "Marians", "unplugged.png");
            Song song = new Song(unpluggedSongs[i], "My Favorites", album);
            currentlyPlaying.add(song);
        }

        String[] accousticaSongs = {"Ude Hawa", "Sath Sayan", "Ran Palase"};

        for (int i = 0; i < 3; i++) {
            AlbumInfo album = AlbumFactory.getAlbum("Sath Sayan", "Marians", "accoustica.png");
            Song song = new Song(accousticaSongs[i], "Driving Playlist", album);
            currentlyPlaying.add(song);
        }

        System.out.println("\nPlaying All Songs");
        for (Song song : currentlyPlaying) {
            song.play();
            System.out.println();
        }

        System.out.println(" Simulation Summary ");
        System.out.println("Total songs being played: " + currentlyPlaying.size());
        System.out.println("Total unique albums created in memory: " + AlbumFactory.getTotalAlbumsCreated());
    }
}