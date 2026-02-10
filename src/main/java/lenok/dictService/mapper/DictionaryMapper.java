package lenok.dictService.mapper;

import lenok.dictService.dto.request.dictionary.CreateDictionaryRequest;
import lenok.dictService.dto.response.dictionary.DictionaryResponse;
import lenok.dictService.model.Dictionary;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DictionaryMapper {
    DictionaryResponse toDictionaryResponse(Dictionary dictionary);
    Dictionary fromCreateDictionaryRequest(CreateDictionaryRequest request);
}
