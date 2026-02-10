package lenok.dictService.controller;

import lenok.dictService.dto.request.dictionaryRecord.CreateDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.SearchDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.UpdateDictionaryRecordRequest;
import lenok.dictService.dto.response.dictionaryRecord.DictionaryRecordResponse;
import lenok.dictService.service.api.DictionaryRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/api/dictionary-records")
public class DictionaryRecordController {
    private final DictionaryRecordService dictionaryRecordService;

    @GetMapping
    public List<DictionaryRecordResponse> getAll() {
        return dictionaryRecordService.getAll();
    }

    @GetMapping("/{dictionaryId}")
    public List<DictionaryRecordResponse> getAllByDictionaryId(@PathVariable UUID dictionaryId) {
        return dictionaryRecordService.getAllByDictionaryId(dictionaryId);
    }

    @PostMapping("/search")
    public List<DictionaryRecordResponse> getAllBySearchRequest(@RequestBody SearchDictionaryRecordRequest request) {
        return dictionaryRecordService.search(request);
    }

    @PostMapping
    public DictionaryRecordResponse create(@RequestBody CreateDictionaryRecordRequest request) {
        return dictionaryRecordService.create(request);
    }

    @PutMapping("/{dictionaryRecordId}")
    public DictionaryRecordResponse update(@PathVariable UUID dictionaryRecordId, @RequestBody UpdateDictionaryRecordRequest request) {
        return dictionaryRecordService.update(request, dictionaryRecordId);
    }

    @DeleteMapping("/{dictionaryRecordId}")
    public void delete(@PathVariable UUID dictionaryRecordId) {
        dictionaryRecordService.delete(dictionaryRecordId);
    }
}
