package com.example.array.service.impl;

import com.example.array.entity.CustomArray;
import com.example.array.service.ArrayService;

public class ArrayServiceImpl implements ArrayService {
    public int findMin(CustomArray array) {
        int[] arr = array.getArray();
        int min = arr[0];
        for (int v : arr) if (v < min) min = v;
        return min;
    }

    public int findMax(CustomArray array) {
        int[] arr = array.getArray();
        int max = arr[0];
        for (int v : arr) if (v > max) max = v;
        return max;
    }

    public int sum(CustomArray array) {
        int s = 0;
        for (int v : array.getArray()) s += v;
        return s;
    }

    public double average(CustomArray array) {
        return (double) sum(array) / array.getArray().length;
    }
}