package lenok.dictService.service.api;

import jakarta.validation.Valid;
import lenok.dictService.dto.request.dictionary.CreateDictionaryRequest;
import lenok.dictService.dto.response.dictionary.DictionaryResponse;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
public interface DictionaryService {
    List<DictionaryResponse> getAll();
    DictionaryResponse create(@Valid CreateDictionaryRequest request);
}
