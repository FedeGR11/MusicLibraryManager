package finalproject;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;

import finalproject.models.*;

public class MusicLibrary {

    private List<Artist> artists;
    private List<Album> albums;

    public MusicLibrary() {
        this.artists = new ArrayList<>();
        this.albums = new ArrayList<>();
    }

    public void addArtist(Artist artist) {
        artists.add(artist);
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }

    public List<Artist> getArtists() {
        return artists;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public Artist findArtistByName(String name) {
        for (Artist artist : artists) {
            if (artist.getArtistName().equalsIgnoreCase(name)) {
                return artist;
            }
        }
        return null;
    }

    public void showAllAlbums() {
        File artistsFolder = new File("Artists");

        if (!artistsFolder.exists() || !artistsFolder.isDirectory()) {
            System.out.println("La carpeta Artists no existe o no es un directorio: " + artistsFolder.getAbsolutePath());
            return;
        }

        File[] artistDirs = artistsFolder.listFiles(File::isDirectory);

        if (artistDirs == null || artistDirs.length == 0) {
            System.out.println("No hay carpetas de artistas dentro de Artists.");
            return;
        }

        for (File artistDir : artistDirs) {
            File[] artistFiles = artistDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

            if (artistFiles == null || artistFiles.length == 0) {
                System.out.println("No se encontró archivo .txt en la carpeta del artista: " + artistDir.getName());
                continue;
            }

            for (File file : artistFiles) {
                System.out.println("=== " + file.getName().replace("_", " ").replace(".txt", "") + " ===");
                System.out.println();

                try (Scanner scanner = new Scanner(file)) {
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine().trim();

                        System.out.println(line);
                    }
                } catch (IOException e) {
                    System.out.println("Error al leer archivo " + file.getName());
                }
                System.out.println();
            }
        }
    }

    public static boolean removeArtist(String artistName) {
        File folder = new File("Artists/" + artistName);
        File file = new File(folder, artistName + ".txt");

        boolean fileDeleted = false;
        boolean folderDeleted = false;

        if (file.exists()) {
            fileDeleted = file.delete();
        }

        if (folder.exists()) {
            folderDeleted = folder.delete();
            if (!folderDeleted) {
                File[] contents = folder.listFiles();
                if (contents != null) {
                    for (File f : contents) {
                        f.delete();
                    }
                }
                folderDeleted = folder.delete();
            }
        }

        if (fileDeleted && folderDeleted) {
            System.out.println("Artista '" + artistName + "' eliminado correctamente.");
            return true;
        } else {
            System.out.println("No se encontro al artista '" + artistName + "'.");
            return false;
        }
    }

    public static void searchAlbumsByArtist(String artistName) {
        File artistFolder = new File("Artists", artistName);
        File artistFile = new File(artistFolder, artistName + ".txt");

        if (!artistFile.exists()) {
            System.out.println("El artista '" + artistName + "' no existe.");
            return;
        }

        System.out.println("Álbumes de " + artistName + ":");
        try (Scanner scanner = new Scanner(artistFile)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.startsWith("- Álbum:")) {
                    System.out.println("  " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo del artista.");
        }
    }

    public static void playAlbum(String artistName, String albumTitle) {
        File artistFolder = new File("Artists", artistName);
        File artistFile = new File(artistFolder, artistName + ".txt");

        if (!artistFile.exists()) {
            System.out.println("El artista '" + artistName + "' no existe.");
            return;
        }

        boolean isAlbumFound = false;
        boolean albumStarted = false;

        try (Scanner scanner = new Scanner(artistFile)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.startsWith("- Álbum:")) {
                    if(albumStarted) {
                        break;
                    }
                if (line.contains(albumTitle)) {
                    System.out.println("Reproduciendo álbum: " + albumTitle);
                    isAlbumFound = true;
                    albumStarted = true;
                }    
                
                } else if (albumStarted && line.trim().matches("\\d+- .*")) {
                    System.out.println(line.trim());
                }
            }
            if (!isAlbumFound) {
            System.out.println("No se encontró el álbum '" + albumTitle + "' para el artista '" + artistName + "'.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo del artista.");
        }   
    }

    public void saveToFile() {
        for (Artist artist : artists) {
            try {
                File folder = new File("Artists/" + artist.getArtistName());
                if (!folder.exists())
                    folder.mkdirs();

                File file = new File(folder, artist.getArtistName() + ".txt");

                List<String> existingLines = new ArrayList<>();
                if (file.exists()) {
                    existingLines = Files.readAllLines(file.toPath());
                }

                boolean hasHeader = existingLines.stream().anyMatch(line -> line.startsWith("Artista:"));

                List<Album> newAlbums = new ArrayList<>();
                for (Album album : artist.getAlbums()) {
                    boolean albumExists = existingLines.stream()
                            .anyMatch(line -> line.contains("- Álbum: " + album.getTitle()));
                    if (!albumExists) {
                        newAlbums.add(album);
                    }
                }

                if (newAlbums.isEmpty()) {
                    System.out.println("No hay nuevos álbumes para guardar de " + artist.getArtistName());
                    continue;
                }

                PrintWriter writer = new PrintWriter(new FileWriter(file, true));

                if (!hasHeader) {
                    writer.println("Artista: " + artist.getArtistName());
                    writer.println("Álbumes:");
                }

                for (Album album : newAlbums) {
                    writer.println("  - Álbum: " + album.getTitle() + " (" + album.getYear() + ")");
                    writer.println("    Canciones:");
                    int index = 1;
                    for (Song song : album.getSongs()) {
                        writer.println("      " + index + "- " + song.getTitle() + " (" + song.getDuration() + "s)");
                        index++;
                    }
                }

                writer.close();
                System.out.println("Archivo guardado: " + file.getAbsolutePath());

            } catch (IOException e) {
                System.out.println("Error al guardar archivo de " + artist.getArtistName() + ": " + e.getMessage());
            }
        }
    }
}
