package lenok.dictService.service.impl;

import lenok.dictService.dto.request.dictionaryRecord.CreateDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.SearchDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.UpdateDictionaryRecordRequest;
import lenok.dictService.dto.response.dictionaryRecord.DictionaryRecordResponse;
import lenok.dictService.mapper.DictionaryRecordMapper;
import lenok.dictService.model.Dictionary;
import lenok.dictService.model.DictionaryRecord;
import lenok.dictService.repository.DictionaryRecordRepository;
import lenok.dictService.repository.DictionaryRepository;
import lenok.dictService.service.api.DictionaryRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DictionaryRecordServiceImpl implements DictionaryRecordService {
    private final DictionaryRecordRepository dictionaryRecordRepository;
    private final DictionaryRecordMapper dictionaryRecordMapper;
    private final DictionaryRepository dictionaryRepository;

    @Override
    public List<DictionaryRecordResponse> getAll() {
        return dictionaryRecordRepository.findAll()
                .stream()
                .map(dictionaryRecordMapper::toDictionaryRecordResponse)
                .toList();
    }

    @Override
    public List<DictionaryRecordResponse> getAllByDictionaryId(UUID dictionaryId) {
        return dictionaryRecordRepository.findByDictionaryId(dictionaryId)
                .stream()
                .map(dictionaryRecordMapper::toDictionaryRecordResponse)
                .toList();
    }

    @Override
    public List<DictionaryRecordResponse> search(SearchDictionaryRecordRequest request) {
        return dictionaryRecordRepository.findBySearchRequest(request)
                .stream()
                .map(dictionaryRecordMapper::toDictionaryRecordResponse)
                .toList();
    }

    @Override
    public DictionaryRecordResponse create(CreateDictionaryRecordRequest request) {
        validateKey(request.getKeyValue(), request.getDictionaryId());

        DictionaryRecord dictionaryRecord = dictionaryRecordMapper.fromCreateDictionaryRecordRequest(request);

        dictionaryRecordRepository.save(dictionaryRecord);

        return dictionaryRecordMapper.toDictionaryRecordResponse(dictionaryRecord);
    }

    @Override
    @Transactional
    public DictionaryRecordResponse update(UpdateDictionaryRecordRequest request, UUID dictionaryRecordId) {
        validateKey(request.getKeyValue(), request.getDictionaryId());

        DictionaryRecord dictionaryRecord = dictionaryRecordRepository.findById(dictionaryRecordId)
                .get();

        dictionaryRecordMapper.updateDictionaryRecordRequest(request, dictionaryRecord);

        return dictionaryRecordMapper.toDictionaryRecordResponse(dictionaryRecord);
    }

    private void validateKey(String key, UUID dictionaryId) {
        Dictionary dictionary = dictionaryRepository.findById(dictionaryId)
                .get();

        if (!key.matches(dictionary.getKeyRegexp())) {
            throw new RuntimeException("Ключ не прошёл валидацию!");
        }
    }

    @Override
    public void delete(UUID dictionaryRecordId) {
        dictionaryRecordRepository.deleteById(dictionaryRecordId);
    }
}
