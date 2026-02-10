package lenok.dictService.controller;

import lenok.dictService.dto.request.dictionary.CreateDictionaryRequest;
import lenok.dictService.dto.response.dictionary.DictionaryResponse;
import lenok.dictService.service.api.DictionaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/dictionaries")
@RequiredArgsConstructor
public class DictionaryController {
    private final DictionaryService dictionaryService;

    @GetMapping
    public List<DictionaryResponse> getAll() {
        return dictionaryService.getAll();
    }

    @PostMapping
    public DictionaryResponse create(@RequestBody CreateDictionaryRequest request) {
        return dictionaryService.create(request);
    }
}
