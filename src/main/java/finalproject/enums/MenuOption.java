package finalproject.enums;

public enum MenuOption {
    ADD_ALBUM(1, "Agregar album"),
    SHOW_ALL_ALBUMS(2, "Mostrar todos los albunes"),
    REMOVE_ARTIST(3, "Eliminar artista"),
    SEARCH_ALBUMS_BY_ARTIST(4, "Buscar discos por artista o banda"),
    PLAY_ALBUM(5, "Reproducir disco"),
    EXIT(0, "Salir");

    private final int code;
    private final String description;

    MenuOption(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public static MenuOption fromCode(int code) {
        for (MenuOption option : values()) {
            if (option.code == code) {
                return option;
            }
        }
        return null;
    }

    public static void printMenu() {
        System.out.println();
        System.out.println("--- Bibloteca Musical ---");
        System.out.println();
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.code + ". " + option.description);
        }
        System.out.print("Seleccione una opción: ");
    }

}