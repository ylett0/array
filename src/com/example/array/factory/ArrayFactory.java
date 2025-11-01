package com.example.array.factory;

import com.example.array.entity.CustomArray;

public class ArrayFactory {
    private static int counter = 0;

    public static CustomArray createFrom(int[] data, String name) {
        int id = ++counter;
        return new CustomArray(id, name, data);
    }
}