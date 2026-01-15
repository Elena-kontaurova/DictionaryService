package lenok.dictService;

import lenok.dictService.consoleUi.DictionaryConsoleApp;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        DictionaryConsoleApp app = new DictionaryConsoleApp();
        app.start();
    }
}