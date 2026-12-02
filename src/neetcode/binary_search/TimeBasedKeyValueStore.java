package neetcode.binary_search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeBasedKeyValueStore {

    private final Map<String, List<Entry>> store = new HashMap<>();

    public TimeBasedKeyValueStore() {

    }

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, vt -> new ArrayList<>())
                .add(new Entry(value, timestamp));
    }

    public String get(String key, int timestamp) {
        List<Entry> list = store.get(key);
        if (list == null || list.isEmpty()) return "";

        Entry last = list.getLast();
        //check if the last element is smaller than searching timestamp, if true -> return and no need to iterate through array
        if (last.timestamp <= timestamp) return last.value;

        return binarySearch(list, timestamp);
    }

    private String binarySearch(List<Entry> list, int timestamp) {
        int left = 0, right = list.size() - 1;
        String result = "";
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).timestamp <= timestamp) {
                result = list.get(mid).value;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    private record Entry(
            String value,
            int timestamp
    ) {}
}
