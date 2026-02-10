package lenok.dictService.service.api;

import jakarta.validation.Valid;
import lenok.dictService.dto.request.dictionaryRecord.CreateDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.SearchDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.UpdateDictionaryRecordRequest;
import lenok.dictService.dto.response.dictionaryRecord.DictionaryRecordResponse;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.UUID;

@Validated
public interface DictionaryRecordService {
    List<DictionaryRecordResponse> getAll();
    List<DictionaryRecordResponse> getAllByDictionaryId(UUID dictionaryId);
    List<DictionaryRecordResponse> search(SearchDictionaryRecordRequest request);
    DictionaryRecordResponse create(@Valid CreateDictionaryRecordRequest request);
    DictionaryRecordResponse update(@Valid UpdateDictionaryRecordRequest request, UUID dictionaryRecordId);
    void delete(UUID dictionaryRecordId);
}
