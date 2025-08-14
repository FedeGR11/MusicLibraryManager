package finalproject.models;

import java.util.ArrayList;
import java.util.List;

public class Album {
    private String title;
    private Artist artist;
    private int year;
    private List<Song> songs;

    public Album(String title, Artist artist, int year) {
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public List<Song> getSongs() {
        return songs;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Artist getArtist() {
        return artist;
    }

}
