// src/service/StatisticsService.java
package service;

import Core.ShelterData;
import Core.StatisticsResult;
import java.time.LocalDate;

public class StatisticsService {
    private final ShelterData data;

    public StatisticsService(ShelterData data) {
        this.data = data;
    }

    public StatisticsResult getStatistics(LocalDate from, LocalDate to) {
        // TODO: dátumintervallum ellenőrzése, bekerült és örökbe fogadott kutyák/macskák összeszámolása
        throw new UnsupportedOperationException("TODO");
    }
}