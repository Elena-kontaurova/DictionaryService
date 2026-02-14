package lenok.dictService.consoleUi;

import lenok.dictService.core.dictionary.Dictionary;
import lenok.dictService.core.exception.IncorrectDictionaryKeyException;
import lenok.dictService.core.storage.DictionaryStorage;
import org.springframework.stereotype.Component;

@Component
public class NumericDictionary extends Dictionary {

    public NumericDictionary(DictionaryStorage numericDictionaryStorage) {
        super(numericDictionaryStorage);
    }

    @Override
    public void validateKey(String key) throws IncorrectDictionaryKeyException {
        if (!key.matches("\\d{5}")) {
            throw new IncorrectDictionaryKeyException("В качестве ключа может быть использовано " +
                    "только числовое название из пяти символов");
        }
    }
}
