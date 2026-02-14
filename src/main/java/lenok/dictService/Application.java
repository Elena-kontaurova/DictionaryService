package lenok.dictService;

import lenok.dictService.consoleUi.DictionaryConsoleApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.io.IOException;

@SpringBootApplication
public class Application {
    public static void main(String[] args) throws IOException {
        ApplicationContext context = SpringApplication.run(Application.class, args);
        DictionaryConsoleApp consoleApp = context.getBean(DictionaryConsoleApp.class);
        consoleApp.start();
    }
}