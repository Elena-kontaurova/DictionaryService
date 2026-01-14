package lenok.dictService.core.dictionary;

import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import lenok.dictService.core.storage.DictionaryStorage;

public class TestDictionary extends Dictionary {
    public TestDictionary(DictionaryStorage storage) {
        super(storage);
    }

    @Override
    public void validateKey(String key) throws IncorrectDictionaryKeyException {

    }
}
