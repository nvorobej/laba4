package task3.model;

import java.io.Serializable;

public abstract class Track implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String title;
    protected String artist;
    protected int duration;
    protected String genre;

    public Track(String title, String artist, int duration, String genre) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.genre = genre;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public abstract String getType();

    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s, %s)",
                getType(), title, artist, getFormattedDuration(), genre);
    }
}