package finalproject.models;

import java.util.ArrayList;
import java.util.List;

public class Artist {
    private String artistName;
    private List<Album> albums;

    public Artist(String artistName) {
        this.artistName = artistName;
        this.albums = new ArrayList<>();
    }

    public String getArtistName() {
        return artistName;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

}
