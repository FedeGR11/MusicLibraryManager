package finalproject;

import java.util.Scanner;

import finalproject.enums.MenuOption;
import finalproject.models.Album;
import finalproject.models.Artist;
import finalproject.models.Song;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MusicLibrary library = new MusicLibrary();

        MenuOption option = null;

        do {
            MenuOption.printMenu();

            try {
                int input = Integer.parseInt(sc.nextLine());
                option = MenuOption.fromCode(input);

                switch (option) {
                    case ADD_ALBUM -> {
                        System.out.print("Nombre del artista: ");
                        String artistName = sc.nextLine();

                        Artist artist = library.findArtistByName(artistName);
                        if (artist == null) {
                            artist = new Artist(artistName);
                            library.addArtist(artist);
                        }

                        System.out.print("Título del álbum: ");
                        String albumTitle = sc.nextLine();
                        
                        int year; 
                        do {
                            System.out.print("Año del álbum: ");
                            try {
                                year = Integer.parseInt(sc.nextLine());
                                if (year < 0){
                                    System.out.println("Error: el año no puede ser negativo.");
                                    continue;
                                }
                                break;
                            } catch (NumberFormatException e) {
                                 System.out.println("Error: debe ingresar un número válido.");
                            }
                        } while (true);                        

                        Album album = new Album(albumTitle, artist, year);

                        System.out.print("¿Cuántas canciones quieres agregar? ");
                        int songCount = Integer.parseInt(sc.nextLine());

                        for (int i = 0; i < songCount; i++) {
                            System.out.println("Canción " + (i + 1) + ":");

                            System.out.print("Título: ");
                            String songTitle = sc.nextLine();

                            System.out.print("Duración (en segundos): ");
                            int duration = Integer.parseInt(sc.nextLine());

                            Song song = new Song(songTitle, artist, duration); 
                            album.addSong(song);
                        }

                        artist.addAlbum(album);

                        library.saveToFile();
                    }
                    case SHOW_ALL_ALBUMS -> {
                        System.out.println("--- Todos los Álbumes ---");
                        library.showAllAlbums();

                    }
                    case REMOVE_ARTIST -> {
                        System.out.print("Ingrese el nombre del artista a borrar: ");
                        String artistName = sc.nextLine();

                        MusicLibrary.removeArtist(artistName);
                    }
                    case SEARCH_ALBUMS_BY_ARTIST -> {
                        System.out.print("Ingrese el nombre del artista: ");
                        String artistName = sc.nextLine();
                        MusicLibrary.searchAlbumsByArtist(artistName);
                    }
                    case PLAY_ALBUM -> {
                        System.out.print("Ingrese el nombre del artista: ");
                        String artistName = sc.nextLine();
                        System.out.print("Ingrese el título del álbum: ");
                        String albumTitle = sc.nextLine();
                        MusicLibrary.playAlbum(artistName, albumTitle);
                    }
                    case EXIT -> {
                        System.out.println("Saliendo del programa...");
                    }
                }

            } catch (Exception e) {
                System.out.println("Error de entrada: debe ingresar una de las opciones del menú");
                option = null; 
            }

        } while (option != MenuOption.EXIT);

        sc.close();
    }
}
