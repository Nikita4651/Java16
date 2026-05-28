package ru.netology.radio;

public class Radio {
    private int currentStation;
    private int currentVolume;


    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentStation(int station) {
        if (station >= 0 && station <= 9) {
            currentStation = station;
        }
    }

    public void next() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prev() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation--;
        }
    }

    public void setCurrentVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            currentVolume = volume;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }
}


// Тест дизайн
// 1. установка радиостанции (0-9)
// 2. установка граничных радиостанции (-1 и 10)
// 3. переключение станции кнопкой next после 9 должно быть - 0
// 4. переключение станции кнопкой prev после 0 должно быть - 9
// 5. переключение громкости от 0 до 100
// 6. граничные переключение громкости -1 и 101
// 7. увеличение до макисимума кнопкой increaseVolume и выше
// 8. уменьшение до минимума кнопкой decreaseVolume и ниже
// 9. многократное переключение станций
// 10. многократное регулирование громкости
