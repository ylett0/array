package com.example.array.service;

import com.example.array.entity.CustomArray;

public interface ArrayService {
    int findMin(CustomArray array);
    int findMax(CustomArray array);
    int sum(CustomArray array);
    double average(CustomArray array);
}