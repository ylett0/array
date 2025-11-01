package com.example.array.warehouse;

import com.example.array.entity.CustomArray;
import com.example.array.observer.Observer;
import com.example.array.service.impl.ArrayServiceImpl;

import java.util.HashMap;
import java.util.Map;

public class Warehouse implements Observer {
    private static Warehouse instance;
    private final Map<Integer, Stats> data = new HashMap<>();
    private final ArrayServiceImpl calc = new ArrayServiceImpl();

    private Warehouse() {}

    public static Warehouse getInstance() {
        if (instance == null) instance = new Warehouse();
        return instance;
    }

    public void register(CustomArray arr) { update(arr); }

    @Override
    public void update(CustomArray arr) {
        Stats s = new Stats();
        s.sum = calc.sum(arr);
        s.avg = calc.average(arr);
        s.min = calc.findMin(arr);
        s.max = calc.findMax(arr);
        data.put(arr.getId(), s);
    }

    public Stats getStats(int id) { return data.get(id); }

    public static class Stats {
        public int sum, min, max;
        public double avg;
        public String toString() {
            return "Stats{sum=" + sum + ", avg=" + avg + ", min=" + min + ", max=" + max + "}";
        }
    }
}