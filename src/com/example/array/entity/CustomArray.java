package com.example.array.entity;

import com.example.array.observer.Observable;
import com.example.array.observer.Observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class CustomArray implements Observable {
    private final int id;
    private String name;
    private int[] array;
    private final List<Observer> observers = new ArrayList<>();

    public CustomArray(int id, String name, int[] array) {
        this.id = id;
        this.name = name;
        this.array = array;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int[] getArray() { return array; }

    public void setElement(int index, int value) {
        array[index] = value;
        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : new ArrayList<>(observers)) {
            o.update(this);
        }
    }

    @Override
    public String toString() {
        return "CustomArray{id=" + id + ", name='" + name + "', array=" + Arrays.toString(array) + "}";
    }
}