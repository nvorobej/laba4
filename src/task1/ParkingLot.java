package task1;

import java.util.Arrays;

public class ParkingLot {
    private String[] places;
    private int size;

    public ParkingLot(int size) {
        this.size = size;
        this.places = new String[size];
        Arrays.fill(places, null);
    }

    public boolean arrive(String carNumber, int desiredPlace) {
        if (desiredPlace < 0 || desiredPlace >= size) {
            System.out.println("Ошибка: места с номером " + desiredPlace + " не существует!");
            return false;
        }

        if (places[desiredPlace] == null) {
            places[desiredPlace] = carNumber;
            System.out.println("Машина " + carNumber + " припарковалась на месте " + desiredPlace);
            return true;
        }

        System.out.println("Место " + desiredPlace + " занято, ищем свободное место правее...");

        for (int i = desiredPlace + 1; i < size; i++) {
            if (places[i] == null) {
                places[i] = carNumber;
                System.out.println("Машина " + carNumber + " припарковалась на месте " + i);
                return true;
            }
        }

        System.out.println("Свободных мест правее нет! Машина " + carNumber + " уехала.");
        return false;
    }

    public boolean leave(String carNumber) {
        for (int i = 0; i < size; i++) {
            if (carNumber.equals(places[i])) {
                places[i] = null;
                System.out.println("Машина " + carNumber + " уехала с места " + i);
                return true;
            }
        }
        System.out.println("Машина " + carNumber + " не найдена на стоянке!");
        return false;
    }

    public boolean leaveByPlace(int place) {
        if (place < 0 || place >= size) {
            System.out.println("Ошибка: места с номером " + place + " не существует!");
            return false;
        }

        if (places[place] == null) {
            System.out.println("Место " + place + " уже свободно!");
            return false;
        }

        String carNumber = places[place];
        places[place] = null;
        System.out.println("Машина " + carNumber + " уехала с места " + place);
        return true;
    }

    public void showStatus() {
        System.out.println("\n=== СОСТОЯНИЕ СТОЯНКИ ===");
        for (int i = 0; i < size; i++) {
            String status = (places[i] == null) ? "[СВОБОДНО]" : "[ЗАНЯТО] " + places[i];
            System.out.println("Место " + i + ": " + status);
        }
        System.out.println();
    }

    public int getFreeSpaces() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (places[i] == null) count++;
        }
        return count;
    }
}