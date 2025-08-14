package finalproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import finalproject.models.Album;
import finalproject.models.Artist;

public class ArtistTest {

    @Test
    @Tag("smoke")
    void testCreateArtist() {
        Artist artist = new Artist("Fede");
        assertNotNull(artist);
        assertEquals("Fede", artist.getArtistName());
    }

    @Test
    @Tag("smoke")
    void testAddAlbum() {
        Artist artist = new Artist("Fede");
        Album album = new Album("Otro", artist, 2023);
        artist.addAlbum(album);
        assertTrue(artist.getAlbums().contains(album));
    }

    @Test
    @Tag("regression")
    public void testSetArtistNameNull() {
        Artist artist = new Artist("Random");
        artist.setArtistName(null);

        assertNull(artist.getArtistName());
    }
    
}
