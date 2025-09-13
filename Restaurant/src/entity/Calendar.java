package entity;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Calendar {
    private Map<LocalDate, List<Slots>> dateListMap = new HashMap<>();

    public Calendar(Map<LocalDate, List<Slots>> dateListMap) {
        this.dateListMap = dateListMap;
    }

    public Calendar() {
    }

    @Override
    public String toString() {
        return "Calendar{" +
                "dateListMap=" + dateListMap +
                '}';
    }

    public Map<LocalDate, List<Slots>> getDateListMap() {
        return dateListMap;
    }

    public void setDateListMap(Map<LocalDate, List<Slots>> dateListMap) {
        this.dateListMap = dateListMap;
    }
}
