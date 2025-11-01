package com.example.array.validator;

import java.util.regex.Pattern;

public class ArrayValidator {
    private static final Pattern VALID_PATTERN = Pattern.compile("^[-?\\d\\s,;–-]+$");

    public boolean isValid(String line) {
        if (line == null || line.trim().isEmpty()) return false;
        return VALID_PATTERN.matcher(line).matches();
    }
}