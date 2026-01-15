package lenok.dictService.core.exception;

public class DictionaryKeyNotFoundException extends RuntimeException {
    public DictionaryKeyNotFoundException() {
        super("Ключ не найден");
    }
}
