package com.example.array.repository;

import com.example.array.entity.CustomArray;
import java.util.ArrayList;
import java.util.List;

public class ArrayRepository {
    private static ArrayRepository instance;
    private final List<CustomArray> storage = new ArrayList<>();

    private ArrayRepository() {}

    public static ArrayRepository getInstance() {
        if (instance == null) instance = new ArrayRepository();
        return instance;
    }

    public void add(CustomArray array) { storage.add(array); }

    public List<CustomArray> findAll() { return new ArrayList<>(storage); }
}