package dev.t4s;

import java.util.ArrayList;
import java.util.LinkedList;

public class Album {

    private String name;
    private String artist;
    private ArrayList<Song> songs;

    public Album(String name, String artist) {
        this.name = name;
        this.artist = artist;
        this.songs = new ArrayList<>();
    }

    public boolean addSong(String title, double duration) {
        if (findSong(title) != null) {
            return false;
        }

        return songs.add(new Song(title, duration));
    }

    private Song findSong(String title) {
        for (var song : songs) {
            if (song.getTitle().equals(title)) {
                return song;
            }
        }
        return null;
    }

    public boolean addToPlayList(int trackNumber, LinkedList<Song> playList) {
        if (trackNumber < 1 || trackNumber > songs.size()) {
            return false;
        }

        return playList.add(songs.get(trackNumber - 1));
    }

    public boolean addToPlayList(String title, LinkedList<Song> playList) {
        var song = findSong(title);
        if (song == null) {
            return false;
        }

        return playList.add(song);
    }
}
