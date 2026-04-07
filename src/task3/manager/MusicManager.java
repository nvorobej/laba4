package task3.manager;

import task3.model.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class MusicManager implements Serializable {
    private static final long serialVersionUID = 1L;

    // Основная коллекция - ArrayList
    private List<Track> tracks;

    // Жанры хранятся в HashMap
    private Map<String, List<Track>> genreMap;

    // Журнал добавления треков хранить в Stack
    private Stack<String> addLog;

    public MusicManager() {
        tracks = new ArrayList<>();
        genreMap = new HashMap<>();
        addLog = new Stack<>();
    }

    // ========== CRUD ОПЕРАЦИИ ==========

    public void addTrack(Track track) {
        tracks.add(track);

        // Обновление HashMap жанров
        genreMap.computeIfAbsent(track.getGenre(), k -> new ArrayList<>()).add(track);

        // Запись в журнал (Stack)
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = timestamp + " - Добавлен трек: " + track.getTitle() + " (" + track.getType() + ")";
        addLog.push(logEntry);

        System.out.println("[LOG] " + logEntry);
    }

    public boolean removeTrack(String title) {
        Track toRemove = tracks.stream()
                .filter(t -> t.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);

        if (toRemove != null) {
            tracks.remove(toRemove);
            // Обновление genreMap
            genreMap.get(toRemove.getGenre()).remove(toRemove);
            if (genreMap.get(toRemove.getGenre()).isEmpty()) {
                genreMap.remove(toRemove.getGenre());
            }
            System.out.println("Удален трек: " + title);
            return true;
        }
        System.out.println("Трек не найден: " + title);
        return false;
    }

    public boolean editTrack(String title, String newArtist, String newGenre) {
        for (Track t : tracks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                // Обновление genreMap
                genreMap.get(t.getGenre()).remove(t);
                if (genreMap.get(t.getGenre()).isEmpty()) {
                    genreMap.remove(t.getGenre());
                }

                t.setArtist(newArtist);
                t.setGenre(newGenre);

                genreMap.computeIfAbsent(newGenre, k -> new ArrayList<>()).add(t);
                System.out.println("Отредактирован трек: " + title);
                return true;
            }
        }
        System.out.println("Трек не найден: " + title);
        return false;
    }

    public List<Track> getAllTracks() {
        return tracks;
    }

    // ========== ПОИСК ==========

    public List<Track> searchByTitle(String keyword) {
        return tracks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Track> searchByArtist(String keyword) {
        return tracks.stream()
                .filter(t -> t.getArtist().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ========== ФИЛЬТРАЦИЯ (Stream API) ==========

    public List<Track> filterByType(String type) {
        return tracks.stream()
                .filter(t -> t.getType().equals(type))
                .collect(Collectors.toList());
    }

    public List<Track> filterByDuration(int minSeconds, int maxSeconds) {
        return tracks.stream()
                .filter(t -> t.getDuration() >= minSeconds && t.getDuration() <= maxSeconds)
                .collect(Collectors.toList());
    }

    // Комбинированный фильтр: тип, длительность, исполнитель
    public List<Track> filter(String type, Integer minDuration, Integer maxDuration, String artist) {
        return tracks.stream()
                .filter(t -> type == null || t.getType().equals(type))
                .filter(t -> minDuration == null || t.getDuration() >= minDuration)
                .filter(t -> maxDuration == null || t.getDuration() <= maxDuration)
                .filter(t -> artist == null || t.getArtist().toLowerCase().contains(artist.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ========== СОРТИРОВКА ==========

    public void sortByTitle(boolean ascending) {
        tracks.sort(Comparator.comparing(Track::getTitle));
        if (!ascending) Collections.reverse(tracks);
    }

    public void sortByArtist(boolean ascending) {
        tracks.sort(Comparator.comparing(Track::getArtist));
        if (!ascending) Collections.reverse(tracks);
    }

    public void sortByDuration(boolean ascending) {
        tracks.sort(Comparator.comparingInt(Track::getDuration));
        if (!ascending) Collections.reverse(tracks);
    }

    // ========== СТАТИСТИКА (DoubleSummaryStatistics, Collectors) ==========

    public Map<String, Long> getCountByType() {
        return tracks.stream().collect(Collectors.groupingBy(Track::getType, Collectors.counting()));
    }

    public DoubleSummaryStatistics getDurationStatistics() {
        return tracks.stream().mapToDouble(Track::getDuration).summaryStatistics();
    }

    public double getAverageDuration() {
        return getDurationStatistics().getAverage();
    }

    public int getMinDuration() {
        return (int) getDurationStatistics().getMin();
    }

    public int getMaxDuration() {
        return (int) getDurationStatistics().getMax();
    }

    // Топ-N исполнителей
    public List<Map.Entry<String, Long>> getTopArtists(int n) {
        return tracks.stream()
                .collect(Collectors.groupingBy(Track::getArtist, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    // Получить все жанры из HashMap
    public Map<String, List<Track>> getGenreMap() {
        return genreMap;
    }

    // Показать журнал добавлений (Stack)
    public void showAddLog() {
        System.out.println("\n=== ЖУРНАЛ ДОБАВЛЕНИЙ (Stack) ===");
        if (addLog.isEmpty()) {
            System.out.println("Журнал пуст.");
        } else {
            for (int i = addLog.size() - 1; i >= 0; i--) {
                System.out.println(addLog.get(i));
            }
        }
    }

    // ========== СОХРАНЕНИЕ И ЗАГРУЗКА (JSON-подобный формат) ==========

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Данные сохранены в " + filename);
        }
    }

    public static MusicManager loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            System.out.println("Данные загружены из " + filename);
            return (MusicManager) ois.readObject();
        }
    }

    // Экспорт в CSV
    public void exportToCSV(String filename) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Тип,Название,Исполнитель,Длительность(сек),Жанр");
            for (Track t : tracks) {
                pw.printf("%s,%s,%s,%d,%s%n", t.getType(), t.getTitle(), t.getArtist(), t.getDuration(), t.getGenre());
            }
            System.out.println("Экспорт в CSV: " + filename);
        }
    }

    // Импорт из CSV
    public void importFromCSV(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine(); // пропускаем заголовок
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String type = parts[0];
                    String title = parts[1];
                    String artist = parts[2];
                    int duration = Integer.parseInt(parts[3]);
                    String genre = parts[4];

                    if (type.equals("Песня")) {
                        Song song = new Song(title, artist, duration, genre, "Импортировано");
                        addTrack(song);
                    } else if (type.equals("Альбом")) {
                        Album album = new Album(title, artist, 2000, genre);
                        addTrack(album);
                    } else if (type.equals("Подкаст")) {
                        Podcast podcast = new Podcast(title, artist, duration, genre, 1, artist);
                        addTrack(podcast);
                    }
                }
            }
            System.out.println("Импорт из CSV завершён!");
        }
    }
}