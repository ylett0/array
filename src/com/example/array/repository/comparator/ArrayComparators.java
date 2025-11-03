package com.example.array.repository.comparator;

import com.example.array.entity.CustomArray;
import java.util.Comparator;

public class ArrayComparators {


    public static final Comparator<CustomArray> BY_ID =
            Comparator.comparingInt(CustomArray::getId);


    public static final Comparator<CustomArray> BY_LENGTH =
            Comparator.comparingInt(a -> a.getArray().length);


    public static final Comparator<CustomArray> BY_FIRST_ELEMENT =
            Comparator.comparingInt(a -> a.getArray()[0]);

    public static final Comparator<CustomArray> BY_SUM =
            Comparator.comparingInt(a -> {
                int sum = 0;
                for (int v : a.getArray()) sum += v;
                return sum;
            });
}