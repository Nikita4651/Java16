package ru.netology.radio;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    void shouldCreateRadioWithDefaultStations() {
        Radio radio = new Radio();
        Assertions.assertEquals(10, radio.getTotalStations());
        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldCreateRadioWithCustomStations() {
        Radio radio = new Radio(7);
        Assertions.assertEquals(7, radio.getTotalStations());
        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldThrowExceptionForInvalidStationsCount() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Radio(-1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Radio(0));
    }

    @Test
    void shouldCycleFromLastToFirstStation() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(4);
        radio.next();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldCycleFromFirstToLastStation() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(0);
        radio.prev();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationAboveLimit() {
        Radio radio = new Radio(3);
        radio.setCurrentStation(5);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationBelowZero() {
        Radio radio = new Radio(3);
        radio.setCurrentStation(-1);
       Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNotIncreaseVolumeAbove100() {
        Radio radio = new Radio();
        radio.setCurrentVolume(100);
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolumeBelow0() {
        Radio radio = new Radio();
        radio.setCurrentVolume(0);
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldIncreaseVolumeWithinRange() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);
        radio.increaseVolume();
        Assertions.assertEquals(51, radio.getCurrentVolume());
    }

    @Test
    void shouldDecreaseVolumeWithinRange() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);
        radio.decreaseVolume();
       Assertions.assertEquals(49, radio.getCurrentVolume());
    }
    @Test
    void shouldIncreaseStationByOneWhenNotLast() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(2);
        radio.next();
        Assertions.assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void shouldDecreaseStationByOneWhenNotFirst() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(2);
        radio.prev();
        Assertions.assertEquals(1, radio.getCurrentStation());
    }

    @Test
    void shouldHandleMultipleNextCalls() {
        Radio radio = new Radio(5);

        radio.next();
        radio.next();
        radio.next();
        Assertions.assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void shouldHandleMultiplePrevCalls() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        radio.prev();
        radio.prev();
        radio.prev();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }
    @Test
    void shouldSetValidVolumeWithinRange() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);
        Assertions.assertEquals(50, radio.getCurrentVolume());
    }

    @Test
    void shouldSetMinimumVolume() {
        Radio radio = new Radio();
        radio.setCurrentVolume(0);
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldSetMaximumVolume() {
        Radio radio = new Radio();
        radio.setCurrentVolume(100);
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldNotSetVolumeBelowZero() {
        Radio radio = new Radio();
        radio.setCurrentVolume(-1);
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldNotSetVolumeAbove100() {
        Radio radio = new Radio();
        radio.setCurrentVolume(101);
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
}