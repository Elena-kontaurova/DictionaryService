package lenok.dictService.core.storage;

import lenok.dictService.core.exception.DictionaryStorageException;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileDictionaryStorage implements DictionaryStorage {
    private final String filePath;

    public FileDictionaryStorage(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public Map<String, String> loadDictionary() {
        Map<String, String> dictionary = new HashMap<>();

        File file = new File(filePath);
        try {
            file.createNewFile();
        }
        catch (IOException e) {
            throw new DictionaryStorageException("Ошибка при создании файла");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.lines().forEach(line -> {
                dictionary.put(line.split(":")[0], line.split(":")[1]);
            });
        }
        catch (IOException e) {
            throw new DictionaryStorageException("Ошибка при чтении файла");
        }

        return dictionary;
    }

    @Override
    public void saveDictionary(Map<String, String> dictionary) {
        File file = new File(filePath);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Map.Entry<String, String> entry : dictionary.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue() + "\n");
            }
        }
        catch (IOException e) {
            throw new DictionaryStorageException("Ошибка при сохранении файла");
        }
    }
}
