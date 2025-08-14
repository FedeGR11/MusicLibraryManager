package finalproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import finalproject.models.*;

public class AlbumTest {
    
    @Test
    @Tag("smoke")
    void testAddSong() {
        Artist artist = new Artist("La Vela Puerca");
        Album album = new Album("De bichos y flores", artist, 2001);
        Song song = new Song("Rebuscado", artist, 180);
        album.addSong(song);
        assertTrue(album.getSongs().contains(song));
    }

    @Test
    @Tag("regression")
    public void testEmptyTitle() {
        Artist artist = new Artist("Los redondos");
        Album album = new Album("", artist, 1997);

        assertEquals("", album.getTitle());
    }
    
    
    @ParameterizedTest
    @Tag("regression")
    @CsvFileSource(resources = "/Album.csv", numLinesToSkip = 1)
    void testSetYear(String title, Artist artist, int year) {
        Album album = new Album(title, artist, year);
        album.setYear(1999);
        assertEquals(1999, album.getYear());
    }
}

