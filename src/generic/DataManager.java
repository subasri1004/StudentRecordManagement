package generic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DataManager<T> {

    private List<T> data = new ArrayList<>();

    // Add data
    public void add(T item) {
        data.add(item);
    }

    // Get all data
    public List<T> getAll() {
        return new ArrayList<>(data);
    }

    // Find data using a condition
    public Optional<T> find(java.util.function.Predicate<T> condition) {
        return data.stream()
                .filter(condition)
                .findFirst();
    }

    // Remove data
    public boolean remove(T item) {
        return data.remove(item);
    }

    // Get total number of records
    public int getCount() {
        return data.size();
    }

    // Clear all data
    public void clear() {
        data.clear();
    }
}
