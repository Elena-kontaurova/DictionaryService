package lenok.dictService.consoleUi;

import lenok.dictService.core.dictionary.Dictionary;
import lenok.dictService.core.exception.DictionaryKeyNotFoundException;
import lenok.dictService.core.exception.DictionaryStorageException;
import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import lenok.dictService.core.storage.DictionaryStorage;
import lenok.dictService.core.storage.FileDictionaryStorage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DictionaryConsoleApp {
    private final BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
    private Dictionary dictionary;

    public void start() throws IOException {
        while (true) {
            System.out.println("Введите цифру для выбора словаря: 1 - латинский 2 - числовой.");
            String choice = consoleIn.readLine();
            if (choice.equals("1")) {
                DictionaryStorage storage = new FileDictionaryStorage("латинский.txt");
                dictionary = new EnglishDictionary(storage);
                menu();
            }
            else if (choice.equals("2")) {
                DictionaryStorage storage = new FileDictionaryStorage("числовой.txt");
                dictionary = new NumericDictionary(storage);
                menu();
            }
            else {System.out.println("Введите число 1 или 2 !!!!");}
        }
    }

    public void menu() throws IOException {
        menu:
        while (true) {
            System.out.println("""
                1 - Получить все записи
                2 - Получить запись по ключу
                3 - Добавить запись
                4 - Удалить запись
                5 - Выйти в главное меню
                """);
            String choice = consoleIn.readLine();
            switch (choice) {
                case "1" -> {
                    getAll();
                }
                 case "2" -> {
                    getByKey();
                 }
                 case "3" -> {
                    put();
                 }
                 case "4" -> {
                    remove();
                 }
                 case "5" -> {
                    break menu;
                 }
            }
        }
    }

    public void getAll() {
        dictionary.getAll()
                .forEach((key, value) -> System.out.println(key + ": " + value));
    }

    public void  getByKey() throws IOException {
        System.out.println("Введите ключ");
        String key = consoleIn.readLine();
        String value;
        try {
            value = dictionary.getByKey(key);
            System.out.println(value);
        }
        catch (DictionaryKeyNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void put() throws IOException {
        System.out.println("Введите пару в ключ значение в формате ключ:значение");
        String input = consoleIn.readLine();
        try {
            dictionary.put(input.split(":")[0], input.split(":")[1]);
        }
        catch (IncorrectDictionaryKeyException | DictionaryStorageException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void remove() throws IOException {
        System.out.println("Введите ключ для удаления записи");
        String key = consoleIn.readLine();
        dictionary.remove(key);
    }
}
