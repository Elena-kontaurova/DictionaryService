package lenok.dictService.consoleUi;

import lenok.dictService.core.dictionary.Dictionary;
import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import lenok.dictService.core.storage.DictionaryStorage;
import org.springframework.stereotype.Component;

@Component
public class EnglishDictionary extends Dictionary {

    public EnglishDictionary(DictionaryStorage englishDictionaryStorage) {
        super(englishDictionaryStorage);
    }

    @Override
    public void validateKey(String key) throws IncorrectDictionaryKeyException {
        if (!key.matches("[a-zA-Z]{4}")) {
            throw new IncorrectDictionaryKeyException("В качестве ключа может быть использована только " +
                    "последовательность из четырех латинских символов");
        }
    }
}
