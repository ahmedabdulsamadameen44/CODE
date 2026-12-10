import java.util.ArrayList;
import java.util.List;

public class Album {
    private String title;
    private int releaseYear;
    private final List<Track> tracks; // 1 : 1..* relationship with Track

    public Album(String title, int releaseYear) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.tracks = new ArrayList<>();
    }

    public void addTrack(Track track) {
        tracks.add(track);
    }

    public String getTitle() {
        return title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public List<Track> getTracks() {
        return tracks;
    }

    @Override
    public String toString() {
        return title + " (" + releaseYear + ")";
    }
}
