package task3.model;

public class Song extends Track {
    private String albumName;

    public Song(String title, String artist, int duration, String genre, String albumName) {
        super(title, artist, duration, genre);
        this.albumName = albumName;
    }

    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { this.albumName = albumName; }

    @Override
    public String getType() { return "Песня"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" (Альбом: %s)", albumName);
    }
}