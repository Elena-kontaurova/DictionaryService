package lenok.dictService.core.storage;

import java.util.Map;

public interface DictionaryStorage {
    Map<String, String> loadDictionary();
    void saveDictionary(Map<String, String> dictionary);
}