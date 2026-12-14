
package edu.auw.wallet;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collection;

public class GenericRegistry<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private HashMap<String, T> records;

    // Constructor
    public GenericRegistry() {
        records = new HashMap<>();
    }

    // Add a record
    public void add(String id, T item) {

        if (id == null || id.isBlank() || item == null) {
            throw new IllegalArgumentException(
                "ID and item are required."
            );
        }

        if (records.containsKey(id)) {
            throw new IllegalArgumentException(
                "Record already exists."
            );
        }

        records.put(id, item);
    }

    // Find a record
    public T find(String id) {
        return records.get(id);
    }

    // Remove a record
    public boolean remove(String id) {
        return records.remove(id) != null;
    }

    // Get all records
    public Collection<T> getAll() {
        return new ArrayList<>(records.values());
    }

    // Get number of records
    public int size() {
        return records.size();
    }

    // Check whether registry is empty
    public boolean isEmpty() {
        return records.isEmpty();
    }
}
