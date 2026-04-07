package task3.model;

import java.util.ArrayList;
import java.util.List;

public class Album extends Track {
    private List<Song> songs;
    private int year;

    public Album(String title, String artist, int year, String genre) {
        super(title, artist, 0, genre);
        this.year = year;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
        updateDuration();
    }

    public List<Song> getSongs() { return songs; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    private void updateDuration() {
        duration = songs.stream().mapToInt(Song::getDuration).sum();
    }

    @Override
    public String getType() { return "Альбом"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" (Год: %d, Треков: %d)", year, songs.size());
    }
}