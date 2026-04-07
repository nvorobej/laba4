package task3;

import task3.manager.MusicManager;
import task3.model.*;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MusicManagerMenu {
    private static MusicManager manager;
    private static final Scanner SCANNER = new Scanner(System.in);
    private static boolean isAdmin = false;

    public static void main(String[] args) {
        boolean created = new File("data").mkdirs();
        if (!created) {
            // папка уже существует или не создалась - игнорируем
        }

        try {
            manager = MusicManager.loadFromFile("data/music_collection.dat");
            System.out.println("Коллекция загружена.");
        } catch (Exception e) {
            manager = new MusicManager();
            System.out.println("Создана новая коллекция.");
        }

        System.out.print("Режим (1 - пользователь, 2 - администратор): ");
        int mode = Integer.parseInt(SCANNER.nextLine());
        if (mode == 2) {
            System.out.print("Введите пароль: ");
            if ("admin123".equals(SCANNER.nextLine())) {
                isAdmin = true;
                System.out.println("Добро пожаловать, администратор!");
            } else {
                System.out.println("Неверный пароль. Режим пользователя.");
            }
        }

        mainMenu();
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n=== МУЗЫКАЛЬНАЯ КОЛЛЕКЦИЯ ===");
            System.out.println("1. Добавить песню");
            System.out.println("2. Добавить альбом");
            System.out.println("3. Добавить подкаст");
            System.out.println("4. Просмотреть коллекцию");
            System.out.println("5. Поиск по названию");
            System.out.println("6. Поиск по исполнителю");
            System.out.println("7. Фильтр по типу");
            System.out.println("8. Фильтр по длительности");
            System.out.println("9. Комбинированный фильтр");
            System.out.println("10. Сортировка по названию");
            System.out.println("11. Сортировка по исполнителю");
            System.out.println("12. Сортировка по длительности");
            System.out.println("13. Статистика");
            System.out.println("14. Показать журнал добавлений");
            System.out.println("15. Показать жанры");
            System.out.println("16. Сохранить данные");
            System.out.println("17. Загрузить данные");
            System.out.println("18. Экспорт в CSV");
            System.out.println("19. Импорт из CSV");

            if (isAdmin) {
                System.out.println("20. Удалить запись (АДМИН)");
                System.out.println("21. Редактировать трек (АДМИН)");
            }

            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            int choice = Integer.parseInt(SCANNER.nextLine());

            if (choice == 0) {
                System.out.println("До свидания!");
                System.exit(0);
            } else if (choice == 1) {
                addSong();
            } else if (choice == 2) {
                addAlbum();
            } else if (choice == 3) {
                addPodcast();
            } else if (choice == 4) {
                viewAll();
            } else if (choice == 5) {
                searchByTitle();
            } else if (choice == 6) {
                searchByArtist();
            } else if (choice == 7) {
                filterByType();
            } else if (choice == 8) {
                filterByDuration();
            } else if (choice == 9) {
                combinedFilter();
            } else if (choice == 10) {
                sortByTitle();
            } else if (choice == 11) {
                sortByArtist();
            } else if (choice == 12) {
                sortByDuration();
            } else if (choice == 13) {
                showStats();
            } else if (choice == 14) {
                manager.showAddLog();
            } else if (choice == 15) {
                showGenres();
            } else if (choice == 16) {
                saveData();
            } else if (choice == 17) {
                loadData();
            } else if (choice == 18) {
                exportCSV();
            } else if (choice == 19) {
                importCSV();
            } else if (choice == 20 && isAdmin) {
                deleteTrack();
            } else if (choice == 21 && isAdmin) {
                editTrack();
            } else {
                System.out.println("Неверный выбор!");
            }
        }
    }

    private static void addSong() {
        try {
            System.out.print("Название: ");
            String title = SCANNER.nextLine();
            System.out.print("Исполнитель: ");
            String artist = SCANNER.nextLine();
            System.out.print("Длительность (сек): ");
            int duration = Integer.parseInt(SCANNER.nextLine());
            System.out.print("Жанр: ");
            String genre = SCANNER.nextLine();
            System.out.print("Альбом: ");
            String album = SCANNER.nextLine();

            manager.addTrack(new Song(title, artist, duration, genre, album));
            System.out.println("Песня добавлена!");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода числа!");
        }
    }

    private static void addAlbum() {
        try {
            System.out.print("Название альбома: ");
            String title = SCANNER.nextLine();
            System.out.print("Исполнитель: ");
            String artist = SCANNER.nextLine();
            System.out.print("Год: ");
            int year = Integer.parseInt(SCANNER.nextLine());
            System.out.print("Жанр: ");
            String genre = SCANNER.nextLine();

            Album album = new Album(title, artist, year, genre);
            System.out.print("Сколько песен добавить? ");
            int count = Integer.parseInt(SCANNER.nextLine());

            for (int i = 0; i < count; i++) {
                System.out.println("Песня " + (i + 1) + ":");
                System.out.print("  Название: ");
                String songTitle = SCANNER.nextLine();
                System.out.print("  Длительность (сек): ");
                int dur = Integer.parseInt(SCANNER.nextLine());
                album.addSong(new Song(songTitle, artist, dur, genre, title));
            }

            manager.addTrack(album);
            System.out.println("Альбом добавлен!");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода!");
        }
    }

    private static void addPodcast() {
        try {
            System.out.print("Название: ");
            String title = SCANNER.nextLine();
            System.out.print("Ведущий: ");
            String host = SCANNER.nextLine();
            System.out.print("Длительность (сек): ");
            int duration = Integer.parseInt(SCANNER.nextLine());
            System.out.print("Жанр: ");
            String genre = SCANNER.nextLine();
            System.out.print("Номер эпизода: ");
            int episode = Integer.parseInt(SCANNER.nextLine());

            manager.addTrack(new Podcast(title, host, duration, genre, episode, host));
            System.out.println("Подкаст добавлен!");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода!");
        }
    }

    private static void viewAll() {
        List<Track> tracks = manager.getAllTracks();
        if (tracks.isEmpty()) {
            System.out.println("Коллекция пуста.");
        } else {
            for (Track t : tracks) {
                System.out.println(t);
            }
        }
    }

    private static void searchByTitle() {
        System.out.print("Ключевое слово: ");
        List<Track> results = manager.searchByTitle(SCANNER.nextLine());
        for (Track t : results) {
            System.out.println(t);
        }
        if (results.isEmpty()) System.out.println("Ничего не найдено.");
    }

    private static void searchByArtist() {
        System.out.print("Исполнитель: ");
        List<Track> results = manager.searchByArtist(SCANNER.nextLine());
        for (Track t : results) {
            System.out.println(t);
        }
        if (results.isEmpty()) System.out.println("Ничего не найдено.");
    }

    private static void filterByType() {
        System.out.print("Тип (Песня/Альбом/Подкаст): ");
        List<Track> results = manager.filterByType(SCANNER.nextLine());
        for (Track t : results) {
            System.out.println(t);
        }
        if (results.isEmpty()) System.out.println("Ничего не найдено.");
    }

    private static void filterByDuration() {
        try {
            System.out.print("Мин. длительность (сек): ");
            int min = Integer.parseInt(SCANNER.nextLine());
            System.out.print("Макс. длительность (сек): ");
            int max = Integer.parseInt(SCANNER.nextLine());
            List<Track> results = manager.filterByDuration(min, max);
            for (Track t : results) {
                System.out.println(t);
            }
            if (results.isEmpty()) System.out.println("Ничего не найдено.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода!");
        }
    }

    private static void combinedFilter() {
        try {
            System.out.print("Тип (Enter - любой): ");
            String type = SCANNER.nextLine();
            if (type.isEmpty()) type = null;

            System.out.print("Мин. длительность (Enter - любая): ");
            String minStr = SCANNER.nextLine();
            Integer min = minStr.isEmpty() ? null : Integer.parseInt(minStr);

            System.out.print("Макс. длительность (Enter - любая): ");
            String maxStr = SCANNER.nextLine();
            Integer max = maxStr.isEmpty() ? null : Integer.parseInt(maxStr);

            System.out.print("Исполнитель (Enter - любой): ");
            String artist = SCANNER.nextLine();
            if (artist.isEmpty()) artist = null;

            List<Track> results = manager.filter(type, min, max, artist);
            for (Track t : results) {
                System.out.println(t);
            }
            if (results.isEmpty()) System.out.println("Ничего не найдено.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода числа!");
        }
    }

    private static void sortByTitle() {
        System.out.print("1 - ASC, 2 - DESC: ");
        boolean asc = Integer.parseInt(SCANNER.nextLine()) == 1;
        manager.sortByTitle(asc);
        System.out.println("Отсортировано!");
        viewAll();
    }

    private static void sortByArtist() {
        System.out.print("1 - ASC, 2 - DESC: ");
        boolean asc = Integer.parseInt(SCANNER.nextLine()) == 1;
        manager.sortByArtist(asc);
        System.out.println("Отсортировано!");
        viewAll();
    }

    private static void sortByDuration() {
        System.out.print("1 - ASC, 2 - DESC: ");
        boolean asc = Integer.parseInt(SCANNER.nextLine()) == 1;
        manager.sortByDuration(asc);
        System.out.println("Отсортировано!");
        viewAll();
    }

    private static void showStats() {
        System.out.println("\n=== СТАТИСТИКА ===");
        System.out.println("По типам: " + manager.getCountByType());

        var stats = manager.getDurationStatistics();
        System.out.println("Средняя длительность: " + stats.getAverage() + " сек");
        System.out.println("Мин. длительность: " + stats.getMin() + " сек");
        System.out.println("Макс. длительность: " + stats.getMax() + " сек");
        System.out.println("Всего треков: " + stats.getCount());

        System.out.println("\nТоп-3 исполнителей:");
        List<Map.Entry<String, Long>> topArtists = manager.getTopArtists(3);
        for (Map.Entry<String, Long> entry : topArtists) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void showGenres() {
        System.out.println("\n=== ЖАНРЫ ===");
        Map<String, List<Track>> genreMap = manager.getGenreMap();
        if (genreMap.isEmpty()) {
            System.out.println("Нет данных.");
        } else {
            for (Map.Entry<String, List<Track>> entry : genreMap.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue().size() + " треков");
                for (Track t : entry.getValue()) {
                    System.out.println("  - " + t.getTitle());
                }
            }
        }
    }

    private static void saveData() {
        try {
            manager.saveToFile("data/music_collection.dat");
        } catch (Exception e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private static void loadData() {
        try {
            manager = MusicManager.loadFromFile("data/music_collection.dat");
        } catch (Exception e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
        }
    }

    private static void exportCSV() {
        try {
            manager.exportToCSV("data/music_collection.csv");
        } catch (Exception e) {
            System.out.println("Ошибка экспорта: " + e.getMessage());
        }
    }

    private static void importCSV() {
        try {
            manager.importFromCSV("data/music_collection.csv");
        } catch (Exception e) {
            System.out.println("Ошибка импорта: " + e.getMessage());
        }
    }

    private static void deleteTrack() {
        System.out.print("Название трека для удаления: ");
        manager.removeTrack(SCANNER.nextLine());
    }

    private static void editTrack() {
        System.out.print("Название трека: ");
        String title = SCANNER.nextLine();
        System.out.print("Новый исполнитель: ");
        String artist = SCANNER.nextLine();
        System.out.print("Новый жанр: ");
        String genre = SCANNER.nextLine();
        manager.editTrack(title, artist, genre);
    }
}