package lenok.dictService.core.dictionary;

import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import lenok.dictService.core.storage.DictionaryStorage;

import java.util.Map;

public abstract class Dictionary {
    private final Map<String, String> dictionary;
    private final DictionaryStorage storage;

    protected Dictionary(DictionaryStorage storage) {
        this.storage = storage;
        this.dictionary = storage.loadDictionary();
    }

    public Map<String, String> getAll() {
        return dictionary;
    }

    public String getByKey(String key) {
        return dictionary.get(key);
    }

    public void put(String key, String value) throws IncorrectDictionaryKeyException {
        validateKey(key);

        dictionary.put(key, value);

        storage.saveDictionary(dictionary);
    }

    public void remove(String key) {
        dictionary.remove(key);

        storage.saveDictionary(dictionary);
    }

    public abstract void validateKey(String key) throws IncorrectDictionaryKeyException;
}
