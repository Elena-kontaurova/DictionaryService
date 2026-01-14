package lenok.dictService;

import lenok.dictService.core.dictionary.Dictionary;
import lenok.dictService.core.dictionary.TestDictionary;
import lenok.dictService.core.storage.DictionaryStorage;
import lenok.dictService.core.storage.FileDictionaryStorage;

public class Main {
    public static void main(String[] args) {
        DictionaryStorage storageOne = new FileDictionaryStorage("dictionaryService.txt");
        Dictionary dictionaryOne = new TestDictionary(storageOne);
    }
}