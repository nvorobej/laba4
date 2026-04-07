package task3.model;

public class Podcast extends Track {
    private int episodeNumber;
    private String host;

    public Podcast(String title, String artist, int duration, String genre, int episodeNumber, String host) {
        super(title, artist, duration, genre);
        this.episodeNumber = episodeNumber;
        this.host = host;
    }

    public int getEpisodeNumber() { return episodeNumber; }
    public void setEpisodeNumber(int episodeNumber) { this.episodeNumber = episodeNumber; }

    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }

    @Override
    public String getType() { return "Подкаст"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" (Эпизод #%d, Ведущий: %s)", episodeNumber, host);
    }
}