import java.util.ArrayList;
import java.util.List;

public class Artist {
    private String name;
    private String genre;
    private final List<Album> albums; // 1 : * relationship with Album

    public Artist(String name, String genre) {
        this.name = name;
        this.genre = genre;
        this.albums = new ArrayList<>();
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    @Override
    public String toString() {
        return name + " [" + genre + "]";
    }
}
