package com.example.array.parser;

import com.example.array.exception.InvalidArrayDataException;

import java.util.Arrays;

public class ArrayParser {
    public int[] parse(String line) throws InvalidArrayDataException {
        try {
            String[] parts = line.trim().split("[,;\\s–-]+");
            return Arrays.stream(parts)
                    .filter(s -> !s.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (NumberFormatException e) {
            throw new InvalidArrayDataException("Некорректная строка: " + line);
        }
    }
}