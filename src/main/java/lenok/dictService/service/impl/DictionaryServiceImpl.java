package lenok.dictService.service.impl;

import lenok.dictService.dto.request.dictionary.CreateDictionaryRequest;
import lenok.dictService.dto.response.dictionary.DictionaryResponse;
import lenok.dictService.mapper.DictionaryMapper;
import lenok.dictService.model.Dictionary;
import lenok.dictService.repository.DictionaryRepository;
import lenok.dictService.service.api.DictionaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DictionaryServiceImpl implements DictionaryService {
    private final DictionaryMapper dictionaryMapper;
    private final DictionaryRepository dictionaryRepository;

    @Override
    public List<DictionaryResponse> getAll() {
        return dictionaryRepository.findAll()
                .stream()
                .map(dictionaryMapper::toDictionaryResponse)
                .toList();
    }

    @Override
    public DictionaryResponse create(CreateDictionaryRequest request) {
        Dictionary dictionary = dictionaryMapper.fromCreateDictionaryRequest(request);
        dictionaryRepository.save(dictionary);
        return dictionaryMapper.toDictionaryResponse(dictionary);
    }
}
