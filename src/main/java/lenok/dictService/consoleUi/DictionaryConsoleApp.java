package lenok.dictService.consoleUi;

import lenok.dictService.core.dictionary.Dictionary;
import lenok.dictService.core.exception.DictionaryKeyNotFoundException;
import lenok.dictService.core.exception.DictionaryStorageException;
import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Component
public class DictionaryConsoleApp {
    private final Dictionary englishDictionary;
    private final Dictionary numericDictionary;

    private Dictionary dictionary;

    private final BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));

    public DictionaryConsoleApp(Dictionary englishDictionary, Dictionary numericDictionary) {
        this.englishDictionary = englishDictionary;
        this.numericDictionary = numericDictionary;
    }

    public void start() throws IOException {
        while (true) {
            System.out.println("Введите цифру для выбора словаря: 1 - латинский 2 - числовой.");
            String choice = consoleIn.readLine();
            if (choice.equals("1")) {
                dictionary = englishDictionary;
                menu();
            } else if (choice.equals("2")) {
                dictionary = numericDictionary;
                menu();
            }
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

    public void getByKey() throws IOException {
        System.out.println("Введите ключ");
        String key = consoleIn.readLine();
        String value;
        try {
            value = dictionary.getByKey(key);
            System.out.println(value);
        } catch (DictionaryKeyNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void put() throws IOException {
        System.out.println("Введите пару в ключ значение в формате ключ:значение");
        String input = consoleIn.readLine();
        String[] parts = input.split(":", 2);
        if (parts.length != 2) {
            System.out.println("Неверный формат. Используйте ключ:значение");
            return;
        }
        try {
            dictionary.put(parts[0], parts[1]);
            System.out.println("Запись успешно добавлена");
        } catch (IncorrectDictionaryKeyException | DictionaryStorageException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void remove() throws IOException {
        System.out.println("Введите ключ для удаления записи");
        String key = consoleIn.readLine();
        dictionary.remove(key);
        System.out.println("Запись успешно удалена");
    }
}