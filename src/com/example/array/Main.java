package com.example.array;

import com.example.array.entity.CustomArray;
import com.example.array.factory.ArrayFactory;
import com.example.array.reader.ArrayFileReader;
import com.example.array.validator.ArrayValidator;
import com.example.array.parser.ArrayParser;
import com.example.array.exception.InvalidArrayDataException;
import com.example.array.repository.ArrayRepository;
import com.example.array.warehouse.Warehouse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.ArrayList;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Запуск программы ===");

        ArrayFileReader reader = new ArrayFileReader();
        ArrayValidator validator = new ArrayValidator();
        ArrayParser parser = new ArrayParser();
        ArrayRepository repo = ArrayRepository.getInstance();
        Warehouse warehouse = Warehouse.getInstance();

        List<String> lines = reader.readLines("data/input.txt");

        for (String line : lines) {
            if (!validator.isValid(line)) {
                logger.warn("Некорректная строка: {}", line);
                continue;
            }
            try {
                int[] arr = parser.parse(line);
                CustomArray custom = ArrayFactory.createFrom(arr, "Array");
                custom.addObserver(warehouse);
                warehouse.register(custom);
                repo.add(custom);
                logger.info("Добавлен массив: {}", custom);
                logger.info("Статистика: {}", warehouse.getStats(custom.getId()));
            } catch (InvalidArrayDataException e) {
                logger.error("Ошибка парсинга: {}", e.getMessage());
            }
        }
        logger.info("=== Завершение работы ===");
    }
}