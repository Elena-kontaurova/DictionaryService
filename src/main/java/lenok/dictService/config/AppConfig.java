package lenok.dictService.config;

import lenok.dictService.core.storage.DictionaryStorage;
import lenok.dictService.core.storage.FileDictionaryStorage;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public DictionaryStorage englishDictionaryStorage() {
        return new FileDictionaryStorage("латинский.txt");
    }

    @Bean
    @Scope("prototype")
    public DictionaryStorage numericDictionaryStorage() {
        return new FileDictionaryStorage("числовой.txt");
    }
}
